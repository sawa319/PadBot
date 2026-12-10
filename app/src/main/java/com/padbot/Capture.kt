package com.padbot

import android.graphics.Bitmap
import android.graphics.PixelFormat
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.media.ImageReader
import android.media.projection.MediaProjection
import android.os.Handler
import android.os.HandlerThread
import android.os.SystemClock
import com.padbot.vision.PixelSource
import java.nio.ByteBuffer
import kotlin.math.abs

/** Một khung hình RGBA đã sao chép (bất biến, an toàn khi đọc từ luồng khác). */
class Frame(
    val w: Int,
    val h: Int,
    private val rowStride: Int,
    private val pixelStride: Int,
    private val data: ByteArray,
    val time: Long,
) {
    /** Màu 0xRRGGBB tại điểm chuẩn hoá (xn, yn). */
    fun rgb(xn: Float, yn: Float): Int {
        val x = (xn * (w - 1)).toInt().coerceIn(0, w - 1)
        val y = (yn * (h - 1)).toInt().coerceIn(0, h - 1)
        val i = y * rowStride + x * pixelStride
        if (i + 2 >= data.size) return 0
        val r = data[i].toInt() and 0xFF
        val g = data[i + 1].toInt() and 0xFF
        val b = data[i + 2].toInt() and 0xFF
        return (r shl 16) or (g shl 8) or b
    }

    /** Màu 0xRRGGBB tại pixel (x, y), đã nằm trong khung. */
    fun rgbAt(x: Int, y: Int): Int {
        val i = y * rowStride + x * pixelStride
        if (i + 2 >= data.size) return 0
        return ((data[i].toInt() and 0xFF) shl 16) or
            ((data[i + 1].toInt() and 0xFF) shl 8) or
            (data[i + 2].toInt() and 0xFF)
    }

    fun matches(p: Probe): Boolean {
        val c = rgb(p.x, p.y)
        return abs(((c shr 16) and 0xFF) - ((p.color shr 16) and 0xFF)) <= p.tol &&
            abs(((c shr 8) and 0xFF) - ((p.color shr 8) and 0xFF)) <= p.tol &&
            abs((c and 0xFF) - (p.color and 0xFF)) <= p.tol
    }

    fun toBitmap(): Bitmap {
        val bw = rowStride / pixelStride
        val need = rowStride * h
        val padded = if (data.size >= need) data else data.copyOf(need)
        val full = Bitmap.createBitmap(bw, h, Bitmap.Config.ARGB_8888)
        full.copyPixelsFromBuffer(ByteBuffer.wrap(padded, 0, need))
        return if (bw == w) full else Bitmap.createBitmap(full, 0, 0, w, h)
    }
}

/** Cầu nối Frame -> PixelSource cho tầng nhận diện bóng/cầu thủ. */
class FrameSource(private val f: Frame) : PixelSource {
    override val width: Int get() = f.w
    override val height: Int get() = f.h
    override fun rgb(x: Int, y: Int): Int = f.rgbAt(x, y)
}

/** Tầng "nhìn": nhận khung hình liên tục từ MediaProjection. */
object Capture {
    @Volatile var latest: Frame? = null
        private set

    /** Ảnh chụp dùng cho hiệu chỉnh (nhấn giữ bong bóng). */
    @Volatile var snapshot: Frame? = null

    private var projection: MediaProjection? = null
    private var display: VirtualDisplay? = null
    private var reader: ImageReader? = null
    private var thread: HandlerThread? = null

    val running: Boolean get() = projection != null

    @Synchronized
    fun start(mp: MediaProjection, w: Int, h: Int, dpi: Int) {
        stop()
        val t = HandlerThread("padbot-capture").also { it.start() }
        val handler = Handler(t.looper)
        thread = t
        projection = mp

        // Android 14 bắt buộc đăng ký callback trước createVirtualDisplay
        mp.registerCallback(object : MediaProjection.Callback() {
            override fun onStop() { stop() }
        }, handler)

        val r = ImageReader.newInstance(w, h, PixelFormat.RGBA_8888, 2)
        r.setOnImageAvailableListener({ ir ->
            val img = try { ir.acquireLatestImage() } catch (e: Exception) { null }
                ?: return@setOnImageAvailableListener
            try {
                val plane = img.planes[0]
                val buf = plane.buffer
                val arr = ByteArray(buf.remaining())
                buf.get(arr)
                latest = Frame(img.width, img.height, plane.rowStride, plane.pixelStride, arr,
                    SystemClock.uptimeMillis())
            } finally {
                img.close()
            }
        }, handler)
        reader = r

        display = mp.createVirtualDisplay(
            "padbot", w, h, dpi,
            DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
            r.surface, null, handler,
        )
    }

    @Synchronized
    fun stop() {
        display?.release(); display = null
        reader?.close(); reader = null
        val p = projection
        projection = null
        try { p?.stop() } catch (_: Exception) {}
        thread?.quitSafely(); thread = null
        latest = null
    }
}
