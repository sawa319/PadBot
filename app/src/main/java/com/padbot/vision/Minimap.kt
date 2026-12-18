package com.padbot.vision

import kotlin.math.abs
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/** Điểm trên sân theo MÉT: x ngang (0..rộng), y dọc (0 = khung thành nhà, dài = khung thành đối thủ). */
data class Pt(val x: Float, val y: Float)

enum class Owner { OURS, THEIRS, LOOSE }

data class Pitch(
    /** Cầu thủ đang điều khiển (áo đỏ có viền đen), null nếu không thấy. */
    val me: Pt?,
    val ours: List<Pt>,
    val opponents: List<Pt>,
    val ball: Pt?,
    val widthM: Float,
    val lengthM: Float,
) {
    fun dist(a: Pt, b: Pt): Float = hypot(a.x - b.x, a.y - b.y)

    /**
     * Ai đang giữ bóng: người (cả hai đội) gần quả bóng nhất, nếu trong vòng `looseM` mét.
     * Biểu tượng bóng trên minimap vẽ sát cạnh người giữ nên không dùng ngưỡng khít.
     */
    fun owner(looseM: Float): Owner {
        val b = ball ?: return Owner.LOOSE
        val o = ours.minOfOrNull { dist(it, b) } ?: Float.MAX_VALUE
        val t = opponents.minOfOrNull { dist(it, b) } ?: Float.MAX_VALUE
        if (min(o, t) > looseM) return Owner.LOOSE
        return if (o <= t) Owner.OURS else Owner.THEIRS
    }
}

/**
 * Đọc minimap (góc nhìn từ trên xuống, không méo phối cảnh): áo đỏ = đội nhà, áo xám = đối thủ,
 * áo đỏ viền đen = cầu thủ đang điều khiển, chấm trắng = bóng. Lấy mẫu từng pixel trong vùng nhỏ.
 */
class MinimapReader(private val cfg: MinimapConfig) {
    private var grid = IntArray(0)
    private var mask = BooleanArray(0)
    private var visited = BooleanArray(0)
    private var stack = IntArray(0)

    private class Raw(val cx: Float, val cy: Float, val area: Int, val x0: Int, val x1: Int, val y0: Int, val y1: Int)

    fun read(src: PixelSource): Pitch {
        val w = src.width
        val h = src.height
        val x0 = (cfg.rect.x0 * w).toInt().coerceIn(0, w - 1)
        val y0 = (cfg.rect.y0 * h).toInt().coerceIn(0, h - 1)
        val x1 = (cfg.rect.x1 * w).toInt().coerceIn(x0 + 1, w)
        val y1 = (cfg.rect.y1 * h).toInt().coerceIn(y0 + 1, h)
        val gw = x1 - x0
        val gh = y1 - y0
        val n = gw * gh
        if (grid.size < n) {
            grid = IntArray(n); mask = BooleanArray(n); visited = BooleanArray(n); stack = IntArray(n)
        }
        for (gy in 0 until gh) for (gx in 0 until gw) grid[gy * gw + gx] = src.rgb(x0 + gx, y0 + gy)

        // 1) Bóng: chấm sáng nhất (nhỏ), lấy blob lớn nhất.
        fillMask(cfg.ball, n, null, 0f, gw)
        val ballRaw = components(gw, gh, cfg.ball.minArea, cfg.ball.maxArea).maxByOrNull { it.area }

        // 2) Đối thủ: màu xám, bỏ vòng viền của quả bóng (cùng tông xám).
        fillMask(cfg.opponent, n, ballRaw, 3.5f, gw)
        val oppRaw = components(gw, gh, cfg.opponent.minArea, cfg.opponent.maxArea)

        // 3) Đội nhà: màu đỏ.
        fillMask(cfg.ours, n, null, 0f, gw)
        val oursRaw = components(gw, gh, cfg.ours.minArea, cfg.ours.maxArea)

        // 4) Cầu thủ đang điều khiển: biểu tượng đỏ có nhiều điểm đen quanh nó.
        var me: Raw? = null
        var best = cfg.outlineMinPixels - 1
        for (o in oursRaw) {
            var dark = 0
            for (y in max(o.y0 - 2, 0)..min(o.y1 + 2, gh - 1))
                for (x in max(o.x0 - 2, 0)..min(o.x1 + 2, gw - 1)) {
                    val c = grid[y * gw + x]
                    if (((c shr 16) and 0xFF) < cfg.outlineMax && ((c shr 8) and 0xFF) < cfg.outlineMax &&
                        (c and 0xFF) < cfg.outlineMax
                    ) dark++
                }
            if (dark > best) { best = dark; me = o }
        }

        val pw = cfg.pitchRect.x1 - cfg.pitchRect.x0
        val ph = cfg.pitchRect.y1 - cfg.pitchRect.y0
        fun toPt(cx: Float, cy: Float): Pt {
            val nx = ((x0 + cx + 0.5f) / w - cfg.pitchRect.x0) / pw
            val ny = ((y0 + cy + 0.5f) / h - cfg.pitchRect.y0) / ph
            return Pt(nx.coerceIn(0f, 1f) * cfg.pitchWidthM, (1f - ny.coerceIn(0f, 1f)) * cfg.pitchLengthM)
        }
        fun pts(list: List<Raw>, unit: Float) = expand(list, unit).map { toPt(it.first, it.second) }

        return Pitch(
            me = me?.let { toPt(it.cx, it.cy) },
            ours = pts(oursRaw, cfg.oursUnitArea),
            opponents = pts(oppRaw, cfg.opponentUnitArea),
            ball = ballRaw?.let { toPt(it.cx, it.cy) },
            widthM = cfg.pitchWidthM,
            lengthM = cfg.pitchLengthM,
        )
    }

    private fun fillMask(spec: ColorSpec, n: Int, exclude: Raw?, exR: Float, gw: Int) {
        val tr = (spec.rgb shr 16) and 0xFF
        val tg = (spec.rgb shr 8) and 0xFF
        val tb = spec.rgb and 0xFF
        val r2 = exR * exR
        for (i in 0 until n) {
            val c = grid[i]
            var ok = abs(((c shr 16) and 0xFF) - tr) <= spec.tol &&
                abs(((c shr 8) and 0xFF) - tg) <= spec.tol &&
                abs((c and 0xFF) - tb) <= spec.tol
            if (ok && exclude != null) {
                val dx = (i % gw) - exclude.cx
                val dy = (i / gw) - exclude.cy
                if (dx * dx + dy * dy <= r2) ok = false
            }
            mask[i] = ok
            visited[i] = false
        }
    }

    private fun components(gw: Int, gh: Int, minArea: Int, maxArea: Int): List<Raw> {
        val n = gw * gh
        val out = ArrayList<Raw>()
        for (start in 0 until n) {
            if (!mask[start] || visited[start]) continue
            var sp = 0
            stack[sp++] = start
            visited[start] = true
            var count = 0
            var sx = 0L
            var sy = 0L
            var mnx = Int.MAX_VALUE; var mxx = -1
            var mny = Int.MAX_VALUE; var mxy = -1
            while (sp > 0) {
                val i = stack[--sp]
                val x = i % gw
                val y = i / gw
                count++; sx += x; sy += y
                mnx = min(mnx, x); mxx = max(mxx, x)
                mny = min(mny, y); mxy = max(mxy, y)
                if (x + 1 < gw) { val j = i + 1; if (mask[j] && !visited[j]) { visited[j] = true; stack[sp++] = j } }
                if (x > 0) { val j = i - 1; if (mask[j] && !visited[j]) { visited[j] = true; stack[sp++] = j } }
                if (y + 1 < gh) { val j = i + gw; if (mask[j] && !visited[j]) { visited[j] = true; stack[sp++] = j } }
                if (y > 0) { val j = i - gw; if (mask[j] && !visited[j]) { visited[j] = true; stack[sp++] = j } }
            }
            if (count in minArea..maxArea) {
                out += Raw(sx.toFloat() / count, sy.toFloat() / count, count, mnx, mxx, mny, mxy)
            }
        }
        return out
    }

    /** Hai biểu tượng chồng lên nhau tạo một blob lớn: tách thành k điểm dọc theo trục dài của hộp bao. */
    private fun expand(list: List<Raw>, unit: Float): List<Pair<Float, Float>> {
        val out = ArrayList<Pair<Float, Float>>()
        for (r in list) {
            if (unit <= 0f || r.area <= 1.5f * unit) { out += r.cx to r.cy; continue }
            val k = (r.area / unit).roundToInt().coerceAtLeast(2)
            val horizontal = (r.x1 - r.x0) >= (r.y1 - r.y0)
            for (i in 0 until k) {
                val t = (i + 0.5f) / k
                if (horizontal) out += (r.x0 + (r.x1 - r.x0 + 1) * t - 0.5f) to r.cy
                else out += r.cx to (r.y0 + (r.y1 - r.y0 + 1) * t - 0.5f)
            }
        }
        return out
    }
}
