package com.padbot

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.os.IBinder

/** Foreground service giữ quyền đọc màn hình (bắt buộc từ Android 10+). */
class CaptureService : Service() {

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL, "PadBot", NotificationManager.IMPORTANCE_LOW)
        )
        val n = Notification.Builder(this, CHANNEL)
            .setContentTitle("PadBot")
            .setContentText("Đang đọc màn hình")
            .setSmallIcon(android.R.drawable.ic_media_play)
            .build()
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(1, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PROJECTION)
        } else {
            startForeground(1, n)
        }

        val code = intent?.getIntExtra(EXTRA_CODE, 0) ?: 0
        val data: Intent? = if (Build.VERSION.SDK_INT >= 33) {
            intent?.getParcelableExtra(EXTRA_DATA, Intent::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent?.getParcelableExtra(EXTRA_DATA)
        }
        if (data == null) { stopSelf(); return START_NOT_STICKY }

        val mp = getSystemService(MediaProjectionManager::class.java).getMediaProjection(code, data)
        if (mp == null) { stopSelf(); return START_NOT_STICKY }

        // Đọc ở nửa độ phân giải: đủ để dò màu, nhẹ hơn 4 lần
        val (w, h) = Screen.size(this)
        Capture.start(mp, w / 2, h / 2, resources.displayMetrics.densityDpi)
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        Capture.stop()
        super.onDestroy()
    }

    companion object {
        const val CHANNEL = "padbot"
        const val EXTRA_CODE = "code"
        const val EXTRA_DATA = "data"
    }
}
