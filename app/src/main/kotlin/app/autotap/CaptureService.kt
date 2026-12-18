package app.autotap

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.Path
import android.graphics.PixelFormat
import android.graphics.Point
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.media.ImageReader
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.provider.Settings
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.TextView
import app.autotap.core.Device
import app.autotap.core.Engine
import app.autotap.core.Frame
import app.autotap.core.Scenario
import kotlin.math.abs

/**
 * Dịch vụ nền: chụp màn hình (MediaProjection) + chạy Engine + nút nổi ▶/⏸.
 */
class CaptureService : Service(), Device {
    companion object {
        const val ACTION_STOP = "app.autotap.STOP"
        private const val CH = "autotap"
        @Volatile
        var engine: Engine? = null
    }

    private val main = Handler(Looper.getMainLooper())
    private var projection: MediaProjection? = null
    private var vd: VirtualDisplay? = null
    private var reader: ImageReader? = null
    private var w = 0
    private var h = 0
    private var dpi = 0
    private var folder = ""
    private var down = false
    private var overlay: View? = null
    private var overlayLp: WindowManager.LayoutParams? = null

    private lateinit var images: AndroidImages
    private var sc: Scenario? = null
    private var scStamp = -1L

    private var rawBmp: Bitmap? = null
    private var lastFrame: Frame? = null
    private var warned = false

    override fun onBind(intent: Intent?): IBinder? = null

    @Suppress("DEPRECATION")
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_STOP) {
            shutdown()
            return START_NOT_STICKY
        }
        if (intent == null) { stopSelf(); return START_NOT_STICKY }
        val fol = intent.getStringExtra("folder")
        if (fol == null) { stopSelf(); return START_NOT_STICKY }
        folder = fol
        val code = intent.getIntExtra("code", 0)
        val data: Intent? = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("data", Intent::class.java)
        } else {
            intent.getParcelableExtra("data")
        }
        if (data == null) { stopSelf(); return START_NOT_STICKY }

        startAsForeground()
        try {
            val mpm = getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
            val p = mpm.getMediaProjection(code, data)
            projection = p
            p.registerCallback(object : MediaProjection.Callback() {
                override fun onStop() { main.post { shutdown() } }
            }, main)
            images = AndroidImages(Store.dir(this, folder))
            val sz = realSize()
            w = sz.x; h = sz.y
            dpi = resources.displayMetrics.densityDpi
            val r = ImageReader.newInstance(w, h, PixelFormat.RGBA_8888, 2)
            reader = r
            vd = p.createVirtualDisplay(
                "autotap", w, h, dpi, DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
                r.surface, null, null,
            )
            val e = Engine(this, images) { Bus.add(it) }
            engine = e
            Bus.running = true
            Bus.add("Đã sẵn sàng. Mở game rồi bấm nút ▶ nổi để chạy.")
            showOverlay()
            Thread { e.loop { currentScenario() } }.also { it.isDaemon = true }.start()
        } catch (e: Exception) {
            Bus.add("Lỗi khởi động: ${e.message}")
            shutdown()
        }
        return START_NOT_STICKY
    }

    private fun startAsForeground() {
        val nm = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        nm.createNotificationChannel(NotificationChannel(CH, "AutoTap", NotificationManager.IMPORTANCE_LOW))
        val stop = PendingIntent.getService(
            this, 0, Intent(this, CaptureService::class.java).setAction(ACTION_STOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        val n = Notification.Builder(this, CH)
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentTitle("AutoTap đang chạy")
            .setContentText("Kịch bản: $folder")
            .addAction(Notification.Action.Builder(null, "Dừng", stop).build())
            .setOngoing(true)
            .build()
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(1, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PROJECTION)
        } else {
            startForeground(1, n)
        }
    }

    // ---------- kịch bản (tự nạp lại khi file đổi) ----------
    @Synchronized
    private fun currentScenario(): Scenario {
        val f = Store.file(this, folder)
        val stamp = f.lastModified()
        val cur = sc
        if (cur == null || stamp != scStamp) {
            val n = Store.load(this, folder)
            if (cur != null) Bus.add("↻ Đã nạp lại kịch bản")
            sc = n
            scStamp = stamp
            lastFrame = null
            images.clear()
            return n
        }
        return cur
    }

    // ---------- chụp màn hình ----------
    @Suppress("DEPRECATION")
    private fun realSize(): Point {
        val p = Point()
        (getSystemService(Context.WINDOW_SERVICE) as WindowManager).defaultDisplay.getRealSize(p)
        return p
    }

    private fun ensureSize() {
        val sz = realSize()
        if (sz.x == w && sz.y == h) return
        w = sz.x; h = sz.y
        val old = reader
        val r = ImageReader.newInstance(w, h, PixelFormat.RGBA_8888, 2)
        reader = r
        vd?.resize(w, h, dpi)
        vd?.surface = r.surface
        runCatching { old?.close() }
        rawBmp = null
        lastFrame = null
    }

    @Synchronized
    override fun grab(): Frame? {
        ensureSize()
        val s = currentScenario()
        if ((w > h) != (s.screenWidth > s.screenHeight)) {
            if (!warned) { warned = true; Bus.add("! Hướng màn hình khác kịch bản (${s.screenWidth}x${s.screenHeight}). Xoay màn hình cho đúng.") }
            return null
        }
        warned = false
        val img = reader?.acquireLatestImage()
        if (img != null) {
            try {
                val pl = img.planes[0]
                val rowPixels = pl.rowStride / pl.pixelStride
                val full = Bitmap.createBitmap(rowPixels, img.height, Bitmap.Config.ARGB_8888)
                full.copyPixelsFromBuffer(pl.buffer)
                rawBmp = if (rowPixels != img.width) Bitmap.createBitmap(full, 0, 0, img.width, img.height) else full
                lastFrame = null
            } finally {
                img.close()
            }
        }
        val raw = rawBmp ?: return null
        var f = lastFrame
        if (f == null || f.w != s.screenWidth || f.h != s.screenHeight) {
            val scaled = Bitmap.createScaledBitmap(raw, s.screenWidth, s.screenHeight, true)
            val px = IntArray(s.screenWidth * s.screenHeight)
            scaled.getPixels(px, 0, s.screenWidth, 0, 0, s.screenWidth, s.screenHeight)
            f = Frame(s.screenWidth, s.screenHeight, px)
            lastFrame = f
        }
        return f
    }

    // ---------- thao tác ----------
    private fun rx(x: Int) = x.toFloat() * w / (sc?.screenWidth ?: w)
    private fun ry(y: Int) = y.toFloat() * h / (sc?.screenHeight ?: h)

    override fun click(x: Int, y: Int, holdMs: Int) {
        val s = ClickService.instance
        if (s == null) { Bus.add("! Chưa bật Trợ năng cho AutoTap"); return }
        val p = Path().apply { moveTo(rx(x), ry(y)) }
        s.gesture(p, holdMs.toLong())
    }

    override fun swipe(x1: Int, y1: Int, x2: Int, y2: Int, ms: Int) {
        val s = ClickService.instance
        if (s == null) { Bus.add("! Chưa bật Trợ năng cho AutoTap"); return }
        val p = Path().apply { moveTo(rx(x1), ry(y1)); lineTo(rx(x2), ry(y2)) }
        s.gesture(p, ms.toLong())
    }

    override fun startIntent(component: String, flags: Int) {
        val cn = ComponentName.unflattenFromString(component)
        if (cn == null) { Bus.add("! Intent sai định dạng: $component"); return }
        val i = Intent(Intent.ACTION_MAIN).setComponent(cn)
            .addFlags(if (flags != 0) flags else Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED)
        try {
            (ClickService.instance ?: this).startActivity(i)
        } catch (e: Exception) {
            Bus.add("! Không mở được $component: ${e.message}")
        }
    }

    // ---------- nút nổi ----------
    private fun showOverlay() {
        if (!Settings.canDrawOverlays(this)) { Bus.add("! Chưa cấp quyền hiện trên ứng dụng khác (không có nút ▶)"); engine?.paused = false; return }
        val wm = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val d = resources.displayMetrics.density
        val tv = TextView(this).apply {
            text = "▶"
            textSize = 20f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setBackgroundColor(0x99000000.toInt())
        }
        val lp = WindowManager.LayoutParams(
            (44 * d).toInt(), (44 * d).toInt(),
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT,
        ).apply { gravity = Gravity.TOP or Gravity.START; x = 20; y = (160 * d).toInt() }
        tv.setOnTouchListener(object : View.OnTouchListener {
            var sx = 0f; var sy = 0f; var ox = 0; var oy = 0; var moved = false
            override fun onTouch(v: View, e: MotionEvent): Boolean {
                when (e.action) {
                    MotionEvent.ACTION_DOWN -> { sx = e.rawX; sy = e.rawY; ox = lp.x; oy = lp.y; moved = false }
                    MotionEvent.ACTION_MOVE -> {
                        val dx = (e.rawX - sx).toInt(); val dy = (e.rawY - sy).toInt()
                        if (abs(dx) > 12 || abs(dy) > 12) moved = true
                        if (moved) { lp.x = ox + dx; lp.y = oy + dy; wm.updateViewLayout(tv, lp) }
                    }
                    MotionEvent.ACTION_UP -> if (!moved) {
                        val en = engine ?: return true
                        en.paused = !en.paused
                        tv.text = if (en.paused) "▶" else "⏸"
                        Bus.add(if (en.paused) "⏸ Tạm dừng" else "▶ Đang chạy")
                    }
                }
                return true
            }
        })
        wm.addView(tv, lp)
        overlay = tv
        overlayLp = lp
    }

    @Suppress("DEPRECATION")
    private fun shutdown() {
        if (down) return
        down = true
        engine?.stopped = true
        engine = null
        overlay?.let { v ->
            runCatching { (getSystemService(Context.WINDOW_SERVICE) as WindowManager).removeView(v) }
        }
        overlay = null
        runCatching { vd?.release() }
        runCatching { reader?.close() }
        runCatching { projection?.stop() }
        Bus.running = false
        stopForeground(true)
        stopSelf()
    }

    override fun onDestroy() {
        shutdown()
        super.onDestroy()
    }
}
