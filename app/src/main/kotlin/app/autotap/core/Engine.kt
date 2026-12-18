package app.autotap.core

interface Device {
    /** Khung hình hiện tại, đã co về đúng kích thước kịch bản (screenWidth x screenHeight). null nếu chưa có. */
    fun grab(): Frame?
    /** Toạ độ theo kích thước kịch bản. Hàm chặn cho tới khi cử chỉ xong. */
    fun click(x: Int, y: Int, holdMs: Int)
    fun swipe(x1: Int, y1: Int, x2: Int, y2: Int, ms: Int)
    fun startIntent(component: String, flags: Int)
}

interface ImageStore { fun load(name: String, scalePct: Int = 100): Frame? }

class Engine(
    private val dev: Device,
    private val images: ImageStore,
    private val log: (String) -> Unit,
) {
    @Volatile var paused = true
    @Volatile var stopped = false
    private val missing = HashSet<String>()

    class CondRes(val matched: Boolean, val satisfied: Boolean, val diff: Double, val cx: Int, val cy: Int)

    fun eval(c: Condition, frame: Frame): CondRes {
        val t = images.load(c.image, c.scale)
        if (t == null) {
            if (missing.add(c.image)) log("! thiếu ảnh: ${c.image}")
            return CondRes(false, !c.expect, 100.0, 0, 0)
        }
        val a = c.area
        val hit = when (c.detect) {
            Detect.EXACT -> Matcher.best(frame, t, a[0], a[1], a[0], a[1])
            Detect.IN_AREA -> {
                val s = c.search ?: a
                Matcher.best(frame, t, s[0], s[1], s[2] - t.w, s[3] - t.h)
            }
            Detect.WHOLE_SCREEN -> Matcher.best(frame, t, 0, 0, frame.w - t.w, frame.h - t.h, coarse = true)
        }
        val matched = hit != null && hit.diff <= c.threshold
        return CondRes(
            matched, matched == c.expect, hit?.diff ?: 100.0,
            if (hit != null) hit.x + t.w / 2 else 0,
            if (hit != null) hit.y + t.h / 2 else 0,
        )
    }

    /** Trả về kết quả từng điều kiện nếu sự kiện thoả, ngược lại null. */
    fun check(ev: Event, frame: Frame): List<CondRes>? {
        if (ev.conditions.isEmpty()) return null
        val rs = ArrayList<CondRes>()
        val or = ev.op == "OR"
        for (c in ev.conditions) {
            val r = eval(c, frame)
            rs.add(r)
            if (!or && !r.satisfied) return null
        }
        return if (or && rs.none { it.satisfied }) null else rs
    }

    private class Preempt(val ev: Event, val rs: List<CondRes>)

    @Volatile private var pending: Preempt? = null
    private var lastPoll = 0L

    fun step(sc: Scenario, frame: Frame) {
        for (ev in sc.events) {
            if (stopped || paused) return
            if (!ev.enabled) continue
            val rs = check(ev, frame) ?: continue
            runChain(sc, ev, rs)
            if (!sc.allMatches) return
        }
    }

    /** Chạy một sự kiện; nếu bị sự kiện "ưu tiên ngắt" chen vào thì chuyển ngay sang sự kiện đó. */
    private fun runChain(sc: Scenario, first: Event, firstRs: List<CondRes>) {
        var cur = first
        var rs = firstRs
        var n = 0
        pending = null
        while (true) {
            log("▶ ${cur.name}")
            run(sc, cur, rs)
            val p = pending
            pending = null
            if (p == null || stopped || paused || ++n >= 20) return
            log("  ⏭ ${cur.name} bị ngắt bởi ${p.ev.name}")
            cur = p.ev
            rs = p.rs
        }
    }

    /** Trong lúc một sự kiện đang chạy, xem có sự kiện bật "ngắt sự kiện khác" nào đã đạt điều kiện không. */
    private fun pollInterrupt(sc: Scenario, running: Event): Boolean {
        val now = System.currentTimeMillis()
        if (now - lastPoll < 100) return false
        lastPoll = now
        val cands = sc.events.filter { it.interrupts && it.enabled && it !== running }
        if (cands.isEmpty()) return false
        val f = try { dev.grab() } catch (e: Exception) { null } ?: return false
        for (e in cands) {
            val r = check(e, f) ?: continue
            pending = Preempt(e, r)
            return true
        }
        return false
    }

    private fun waitFor(sc: Scenario, ev: Event, ms: Long) {
        var left = ms
        while (left > 0 && !stopped && !paused) {
            val s = minOf(left, 50L)
            Thread.sleep(s)
            left -= s
            if (pollInterrupt(sc, ev)) return
        }
    }

    private fun run(sc: Scenario, ev: Event, rs: List<CondRes>) {
        for ((i, a) in ev.actions.withIndex()) {
            if (stopped || paused || pending != null) return
            if (i > 0 && a.type != "WAIT" && pollInterrupt(sc, ev)) return
            when (a.type) {
                "WAIT" -> waitFor(sc, ev, a.ms.toLong())
                "CLICK" -> {
                    val p = if (a.on == "DETECTED") detectedPos(a, rs) else Pair(a.x, a.y)
                    if (p != null) dev.click(p.first, p.second, a.holdMs)
                    else log("  ! không có vị trí để bấm (${ev.name})")
                }
                "SWIPE" -> dev.swipe(a.x, a.y, a.x2, a.y2, a.ms)
                "INTENT" -> dev.startIntent(a.component, a.flags)
            }
        }
    }

    private fun detectedPos(a: Action, rs: List<CondRes>): Pair<Int, Int>? {
        val r = if (a.cond >= 0) rs.getOrNull(a.cond)?.takeIf { it.matched }
        else rs.firstOrNull { it.matched }
        return r?.let { Pair(it.cx, it.cy) }
    }

    fun sleepMs(ms: Long) {
        var left = ms
        while (left > 0 && !stopped && !paused) {
            val s = minOf(left, 50L)
            Thread.sleep(s)
            left -= s
        }
    }

    fun loop(scenario: () -> Scenario) {
        while (!stopped) {
            if (paused) { Thread.sleep(100); continue }
            val sc = scenario()
            val f = try { dev.grab() } catch (e: Exception) { null }
            if (f == null) { Thread.sleep(250); continue }
            try { step(sc, f) } catch (e: Exception) { log("Lỗi: ${e.message}") }
            sleepMs(sc.loopDelayMs.toLong())
        }
    }

    /** Dùng cho nút "Thử ngay": cho biết độ khác biệt hiện tại của từng điều kiện. */
    fun probe(ev: Event): List<String> {
        val f = dev.grab() ?: return listOf("Chưa có khung hình (chưa chạy dịch vụ chụp màn hình, hoặc màn hình đang xoay sai hướng).")
        if (ev.conditions.isEmpty()) return listOf("Sự kiện chưa có điều kiện nào.")
        return ev.conditions.mapIndexed { i, c ->
            val r = eval(c, f)
            val d = String.format("%.1f", r.diff)
            "#${i + 1} ${c.name}: khác biệt $d% (ngưỡng ${c.threshold}) → " +
                (if (r.matched) "THẤY" else "không thấy") + (if (r.satisfied) " ✓" else " ✗")
        }
    }
}
