package com.padbot

import android.accessibilityservice.AccessibilityService
import android.annotation.SuppressLint
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import android.widget.TextView
import android.widget.Toast
import kotlin.math.abs

/**
 * Dịch vụ chính: bong bóng nổi + vòng lặp bot.
 *  - Chạm bong bóng: chạy / dừng.
 *  - Nhấn giữ bong bóng: chụp khung hình để hiệu chỉnh.
 *  - Kéo bong bóng: di chuyển.
 */
class BotService : AccessibilityService() {

    companion object {
        @Volatile var instance: BotService? = null
            private set
        private const val COLOR_IDLE = 0xCC333333.toInt()
        private const val COLOR_RUN = 0xCC2E7D32.toInt()
    }

    private val handler = Handler(Looper.getMainLooper())
    private var bubble: TextView? = null
    private var running = false
    private var generation = 0
    private var touch: TouchController? = null
    private var brain: Brain? = null

    override fun onServiceConnected() {
        instance = this
        addBubble()
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}

    override fun onInterrupt() { stopBot() }

    override fun onDestroy() {
        stopBot()
        bubble?.let { runCatching { getSystemService(WindowManager::class.java).removeView(it) } }
        bubble = null
        instance = null
        super.onDestroy()
    }

    // ---------------- vòng lặp ----------------

    private fun startBot() {
        val cfg = try {
            Config.load(this)
        } catch (e: Exception) {
            toast("Cấu hình lỗi: ${e.message}"); return
        }
        if (!Capture.running) toast("Chưa bật đọc màn hình – bot sẽ không nhận diện được gì")
        val (w, h) = Screen.size(this)
        touch = TouchController(this, handler, cfg, w, h)
        brain = Brain(cfg)
        running = true
        val gen = ++generation
        tick(gen)
    }

    private fun tick(gen: Int) {
        if (!running || gen != generation) return
        val t = touch ?: return
        val b = brain ?: return
        val now = SystemClock.uptimeMillis()
        val frame = Capture.latest?.takeIf { now - it.time < 500 }  // bỏ khung hình cũ
        b.step(frame, t, now)
        setBubble("■ ${b.state} ${b.debug}".trim(), COLOR_RUN)
        t.flush { tick(gen) }
    }

    private fun stopBot() {
        if (!running) return
        running = false
        generation++
        touch?.let { it.releaseAll(); it.flush {} }  // nhấc mọi ngón đang giữ
        setBubble("▶", COLOR_IDLE)
    }

    private fun toggle() = if (running) stopBot() else startBot()

    private fun snapshot() {
        val f = Capture.latest
        if (f == null) {
            toast("Chưa bật đọc màn hình")
        } else {
            Capture.snapshot = f
            toast("Đã chụp – mở PadBot > Xem ảnh chụp để lấy toạ độ/màu")
        }
    }

    // ---------------- bong bóng ----------------

    @SuppressLint("ClickableViewAccessibility")
    private fun addBubble() {
        val wm = getSystemService(WindowManager::class.java)
        val bg = GradientDrawable().apply { cornerRadius = 48f; setColor(COLOR_IDLE) }
        val tv = TextView(this).apply {
            text = "▶"
            textSize = 14f
            setTextColor(Color.WHITE)
            setPadding(32, 18, 32, 18)
            background = bg
        }
        val lp = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT,
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            // Đặt trên cùng, bên phải đồng hồ trận đấu để không che vùng dò màu
            x = Screen.size(this@BotService).first * 45 / 100; y = 0
        }

        var downX = 0f; var downY = 0f; var startX = 0; var startY = 0; var moved = false
        tv.setOnTouchListener { v, e ->
            when (e.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    downX = e.rawX; downY = e.rawY; startX = lp.x; startY = lp.y; moved = false
                }
                MotionEvent.ACTION_MOVE -> {
                    val dx = e.rawX - downX; val dy = e.rawY - downY
                    if (abs(dx) > 12 || abs(dy) > 12) moved = true
                    if (moved) {
                        lp.x = startX + dx.toInt(); lp.y = startY + dy.toInt()
                        wm.updateViewLayout(v, lp)
                    }
                }
                MotionEvent.ACTION_UP -> if (!moved) {
                    if (e.eventTime - e.downTime > 600) snapshot() else toggle()
                }
            }
            true
        }
        wm.addView(tv, lp)
        bubble = tv
    }

    private fun setBubble(text: String, color: Int) {
        bubble?.let {
            it.text = text
            (it.background as? GradientDrawable)?.setColor(color)
        }
    }

    private fun toast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}
