package com.padbot

import kotlin.random.Random

/**
 * TẦNG QUYẾT ĐỊNH – tương đương IS35FtLd4IO trong app gốc.
 *
 * 1) Nhận diện trạng thái màn hình bằng các điểm dò màu trong cấu hình ("states").
 * 2) Chọn hành động cho trạng thái đó và ra lệnh cho TouchController.
 *
 * Đây là logic MẪU, cố tình đơn giản: chưa biết vị trí bóng/cầu thủ nên chỉ
 * chạy theo hướng tấn công và chuyền/sút theo nhịp ngẫu nhiên. Thay các hàm
 * attack()/defend() bằng chiến thuật của bạn.
 */
class Brain(private val cfg: Config) {
    var state = "no_frame"
        private set

    private val rnd = Random(System.nanoTime())
    private var lastMenuTap = 0L
    private var nextAction = 0L
    private var wander = 0f

    fun classify(f: Frame?): String {
        if (f == null) return "no_frame"
        for ((name, probes) in cfg.states) {
            if (probes.isNotEmpty() && probes.all { f.matches(it) }) return name
        }
        return "unknown"
    }

    fun step(f: Frame?, t: TouchController, now: Long) {
        val s = classify(f)
        if (s != state) {
            state = s
            nextAction = now + 300   // chờ một chút khi vừa đổi trạng thái
        }

        val menuPoint = cfg.menuTaps[s]
        when {
            menuPoint != null -> {
                t.releaseAll()
                if (now - lastMenuTap > 1500) { t.tapAt(menuPoint); lastMenuTap = now }
            }
            s == "attacking" -> attack(t, now)
            s == "defending" -> defend(t, now)
            else -> t.releaseAll()   // không nhận ra màn hình -> buông tay, an toàn
        }
    }

    /** Hướng chạy lệch dần ngẫu nhiên quanh hướng chính, trông tự nhiên hơn. */
    private fun drift() {
        wander = (wander + rnd.nextFloat() * 16f - 8f).coerceIn(-35f, 35f)
    }

    private fun attack(t: TouchController, now: Long) {
        drift()
        t.hold("pressure", false)
        t.joystick(cfg.attackAngle + wander, 1f)
        t.hold("sprint", true)
        if (now >= nextAction) {
            val r = rnd.nextFloat()
            when {
                r < 0.55f -> t.tap("pass")
                r < 0.80f -> t.tap("through")
                else -> t.tap("shoot", 220)
            }
            nextAction = now + 900 + rnd.nextLong(900)
        }
    }

    private fun defend(t: TouchController, now: Long) {
        drift()
        t.hold("sprint", false)
        t.joystick(cfg.attackAngle + 180f + wander, 0.8f)
        t.hold("pressure", true)
        if (now >= nextAction) {
            t.tap("tackle")
            nextAction = now + 1200 + rnd.nextLong(800)
        }
    }
}
