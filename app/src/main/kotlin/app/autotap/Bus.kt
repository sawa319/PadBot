package app.autotap

import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/** Trạng thái dùng chung giữa dịch vụ nền và giao diện. */
object Bus {
    private val main = Handler(Looper.getMainLooper())
    val log = mutableStateListOf<String>()
    var running by mutableStateOf(false)

    fun add(s: String) {
        main.post {
            log.add(s)
            while (log.size > 150) log.removeAt(0)
        }
    }
}
