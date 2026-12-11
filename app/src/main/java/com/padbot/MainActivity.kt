package com.padbot

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.text.InputType
import android.view.Gravity
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import com.padbot.vision.Blob
import com.padbot.vision.Detector
import com.padbot.vision.Minimap
import java.util.Locale

/** Màn hình cài đặt: cấp quyền, hiệu chỉnh toạ độ/màu, sửa cấu hình JSON. */
class MainActivity : Activity() {

    private lateinit var status: TextView
    private lateinit var pick: TextView
    private lateinit var image: ImageView
    private lateinit var editor: EditText
    private var snap: Bitmap? = null

    @SuppressLint("ClickableViewAccessibility", "SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
        }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 36, 36, 36)
        }
        fun add(v: android.view.View) = root.addView(v)
        fun button(text: String, action: () -> Unit) =
            add(Button(this).apply { this.text = text; setOnClickListener { action() } })
        fun label(text: String) = add(TextView(this).apply { this.text = text; setPadding(0, 24, 0, 8) })

        status = TextView(this).apply { textSize = 15f }
        add(status)

        button("1. Bật dịch vụ trợ năng PadBot") {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }
        button("2. Cho phép đọc màn hình") {
            val mpm = getSystemService(MediaProjectionManager::class.java)
            startActivityForResult(mpm.createScreenCaptureIntent(), REQ_CAPTURE)
        }
        button("Dừng đọc màn hình") {
            stopService(Intent(this, CaptureService::class.java))
            status.postDelayed({ refresh() }, 300)
        }

        label("HIỆU CHỈNH: vào game, NHẤN GIỮ bong bóng để chụp màn hình, quay lại đây bấm " +
            "\"Xem ảnh chụp\" rồi chạm vào ảnh để lấy toạ độ + màu (dán vào JSON bên dưới).")
        button("Xem ảnh chụp") { showSnapshot() }
        label("KIỂM TRA NHẬN DIỆN: chạy bộ phát hiện bóng/cầu thủ (khối \"vision\" trong JSON bên dưới, " +
            "chưa cần lưu) lên ảnh chụp. Vòng hồng = bóng, lục lam = cầu thủ mình, vàng = đối thủ, trắng = mũi tên đánh dấu.")
        button("Thử nhận diện trên ảnh chụp") { detectOnSnapshot() }

        pick = TextView(this).apply {
            typeface = Typeface.MONOSPACE
            setTextIsSelectable(true)
        }
        add(pick)

        image = ImageView(this).apply {
            adjustViewBounds = true
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
            )
            setOnTouchListener { v, e ->
                val bmp = snap
                if (bmp != null && e.action == MotionEvent.ACTION_UP && v.width > 0 && v.height > 0) {
                    val xn = (e.x / v.width).coerceIn(0f, 1f)
                    val yn = (e.y / v.height).coerceIn(0f, 1f)
                    val c = bmp.getPixel(
                        (xn * (bmp.width - 1)).toInt(), (yn * (bmp.height - 1)).toInt()
                    ) and 0xFFFFFF
                    pick.text = String.format(
                        Locale.US,
                        "{ \"x\": %.3f, \"y\": %.3f, \"color\": \"#%06X\", \"tol\": 30 }", xn, yn, c
                    )
                }
                true
            }
        }
        add(image)

        label("CẤU HÌNH (layout.json):")
        editor = EditText(this).apply {
            typeface = Typeface.MONOSPACE
            textSize = 12f
            gravity = Gravity.TOP
            minLines = 14
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE or
                InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
            setHorizontallyScrolling(false)
            setText(Config.loadText(this@MainActivity))
        }
        add(editor)

        button("Lưu cấu hình") {
            try {
                Config.save(this, editor.text.toString())
                toast("Đã lưu. Dừng rồi chạy lại bong bóng để áp dụng.")
            } catch (e: Exception) {
                toast("JSON lỗi: ${e.message}")
            }
        }
        button("Khôi phục mặc định") {
            Config.reset(this)
            editor.setText(Config.loadText(this))
        }

        setContentView(ScrollView(this).apply { addView(root) })
    }

    override fun onResume() {
        super.onResume()
        refresh()
    }

    @SuppressLint("SetTextI18n")
    private fun refresh() {
        val a11y = if (BotService.instance != null) "BẬT" else "TẮT"
        val cap = if (Capture.running) "BẬT" else "TẮT"
        status.text = "Trợ năng: $a11y   |   Đọc màn hình: $cap"
    }

    private fun showSnapshot() {
        val f = Capture.snapshot
        if (f == null) {
            toast("Chưa có ảnh chụp. Vào game và nhấn giữ bong bóng.")
            return
        }
        snap = f.toBitmap()
        image.setImageBitmap(snap)
        pick.text = "Ảnh ${f.w}x${f.h} – chạm vào ảnh để lấy điểm"
    }

    private fun detectOnSnapshot() {
        val f = Capture.snapshot
        if (f == null) {
            toast("Chưa có ảnh chụp. Vào game và nhấn giữ bong bóng.")
            return
        }
        val full = try {
            Config.parse(editor.text.toString())
        } catch (e: Exception) {
            toast("JSON lỗi: ${e.message}")
            return
        }
        val cfg = full.vision.copy(enabled = true)
        val det = Detector(cfg).detect(FrameSource(f))
        val base = f.toBitmap()
        snap = base                                   // ảnh gốc vẫn dùng để chạm lấy màu
        val shown = base.copy(Bitmap.Config.ARGB_8888, true)
        val canvas = Canvas(shown)
        fun ring(list: List<Blob>, color: Int) {
            val paint = Paint().apply { style = Paint.Style.STROKE; strokeWidth = 3f; this.color = color }
            for (b in list) canvas.drawCircle(b.x * shown.width, b.y * shown.height, 14f, paint)
        }
        ring(det.ball, Color.MAGENTA)
        ring(det.self, Color.CYAN)
        ring(det.opponents, Color.YELLOW)
        ring(det.marker, Color.WHITE)
        image.setImageBitmap(shown)
        pick.text = "Thấy: bóng ${det.ball.size} | mình ${det.self.size} | đối thủ ${det.opponents.size}" +
            (if (cfg.marker != null) " | mũi tên ${det.marker.size}" else "")
        full.minimap?.let { mc ->
            val m = Minimap(mc).detect(FrameSource(f))
            pick.append("\nMinimap: bóng ${m.ball.size} | mình ${m.self.size} | đối thủ ${m.opponents.size}" +
                " | đang điều khiển ${m.marker.size}")
        }
    }

    @Deprecated("Activity API cũ nhưng vẫn hoạt động, không cần AndroidX")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQ_CAPTURE && resultCode == RESULT_OK && data != null) {
            val i = Intent(this, CaptureService::class.java)
                .putExtra(CaptureService.EXTRA_CODE, resultCode)
                .putExtra(CaptureService.EXTRA_DATA, data)
            startForegroundService(i)
            status.postDelayed({ refresh() }, 500)
        }
    }

    private fun toast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()

    companion object {
        private const val REQ_CAPTURE = 42
    }
}
