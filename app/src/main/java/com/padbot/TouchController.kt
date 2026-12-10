package com.padbot

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.accessibilityservice.GestureDescription.StrokeDescription
import android.graphics.Path
import android.graphics.PointF
import android.os.Handler
import kotlin.math.cos
import kotlin.math.sin

/**
 * TẦNG CHẠM – tương đương Q772jPQaU7r / LPm4_wfVKIre trong app gốc.
 *
 * Mỗi "tick" gom mọi thao tác thành MỘT GestureDescription nhiều ngón:
 *  - Ngón giữ (joystick, nút giữ như sprint): dùng continueStroke để ngón không bị nhấc
 *    giữa các tick, nhờ vậy vừa giữ joystick vừa bấm nút được.
 *  - Ngón bấm (pass/shoot...): nét ngắn, kết thúc trong tick.
 * Tick sau chỉ được gửi khi tick trước xong (onCompleted), vì gửi gesture mới
 * giữa chừng sẽ huỷ gesture đang chạy.
 */
class TouchController(
    private val svc: AccessibilityService,
    private val handler: Handler,
    private val cfg: Config,
    private val sw: Int,
    private val sh: Int,
) {
    private class Pointer(val origin: () -> PointF) {
        var target: PointF? = null              // vị trí mong muốn, null = nhấc ngón
        var stroke: StrokeDescription? = null   // nét đang giữ từ tick trước
        var last: PointF? = null                // điểm cuối của nét đó
    }

    private val joy = Pointer { px(cfg.joystick) }
    private val held = LinkedHashMap<String, Pointer>()
    private val taps = ArrayDeque<Pair<PointF, Long>>()

    fun px(p: P) = PointF(p.x * sw, p.y * sh)

    /** Đẩy joystick theo góc (độ, 0 = phải, 90 = lên) với lực 0..1. */
    fun joystick(angleDeg: Float, strength: Float = 1f) {
        val c = px(cfg.joystick)
        val r = cfg.joyRadius * sh * strength.coerceIn(0f, 1f)
        val a = Math.toRadians(angleDeg.toDouble())
        joy.target = PointF(c.x + (r * cos(a)).toFloat(), c.y - (r * sin(a)).toFloat())
    }

    fun releaseJoystick() { joy.target = null }

    /** Giữ / thả một nút (ví dụ "sprint"). */
    fun hold(name: String, on: Boolean) {
        val p = cfg.buttons[name] ?: return
        val ptr = held.getOrPut(name) { Pointer { px(p) } }
        ptr.target = if (on) px(p) else null
    }

    /** Bấm nhanh một nút theo tên; holdMs dài hơn = lực mạnh hơn (sút/chuyền bổng). */
    fun tap(name: String, holdMs: Long = 70) {
        cfg.buttons[name]?.let { tapAt(it, holdMs) }
    }

    fun tapAt(p: P, holdMs: Long = 70) {
        if (taps.size < 4) taps.addLast(px(p) to holdMs)
    }

    fun releaseAll() {
        joy.target = null
        held.values.forEach { it.target = null }
        taps.clear()
    }

    private fun allPointers(): List<Pointer> = listOf(joy) + held.values

    private fun resetPointers() {
        allPointers().forEach { it.stroke = null; it.last = null }
    }

    /** Gửi thao tác của tick hiện tại; gọi [done] khi xong để chạy tick kế. */
    fun flush(done: () -> Unit) {
        val pointers = allPointers()
        val maxStrokes = GestureDescription.getMaxStrokeCount()
        val busy = pointers.count { it.target != null || it.stroke != null }

        val myTaps = ArrayList<Pair<PointF, Long>>()
        while (taps.isNotEmpty() && busy + myTaps.size < maxStrokes) myTaps.add(taps.removeFirst())

        val dur = maxOf(cfg.tickMs, myTaps.maxOfOrNull { it.second } ?: 0L)
        val builder = GestureDescription.Builder()
        var n = 0

        for (ptr in pointers) {
            strokeFor(ptr, dur)?.let { builder.addStroke(it); n++ }
        }
        for ((pt, ms) in myTaps) {
            val path = Path().apply { moveTo(pt.x, pt.y); lineTo(pt.x + 1f, pt.y) }
            builder.addStroke(StrokeDescription(path, 0, ms))
            n++
        }

        if (n == 0) { handler.postDelayed(done, cfg.tickMs); return }

        val ok = try {
            svc.dispatchGesture(builder.build(), object : AccessibilityService.GestureResultCallback() {
                override fun onCompleted(g: GestureDescription?) { handler.post(done) }
                override fun onCancelled(g: GestureDescription?) { resetPointers(); handler.post(done) }
            }, handler)
        } catch (e: Exception) {
            false
        }
        if (!ok) { resetPointers(); handler.postDelayed(done, cfg.tickMs) }
    }

    private fun strokeFor(ptr: Pointer, dur: Long): StrokeDescription? {
        val target = ptr.target
        val prev = ptr.stroke
        val last = ptr.last

        if (target == null) {
            // Nhấc ngón: nối tiếp nét cũ thêm 1ms rồi kết thúc
            if (prev == null || last == null) return null
            val path = Path().apply { moveTo(last.x, last.y); lineTo(last.x + 1f, last.y) }
            ptr.stroke = null; ptr.last = null
            return prev.continueStroke(path, 0, 1, false)
        }

        val continuing = prev != null && last != null
        val from = if (continuing) last!! else ptr.origin()
        val to = if (from.x == target.x && from.y == target.y) PointF(target.x + 1f, target.y) else target
        val path = Path().apply { moveTo(from.x, from.y); lineTo(to.x, to.y) }

        val s = if (continuing) prev!!.continueStroke(path, 0, dur, true)
                else StrokeDescription(path, 0, dur, true)
        ptr.stroke = s
        ptr.last = to
        return s
    }
}
