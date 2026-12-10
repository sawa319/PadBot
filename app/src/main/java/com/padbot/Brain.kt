package com.padbot

import com.padbot.vision.Action
import com.padbot.vision.Phase
import com.padbot.vision.VisionPipeline
import kotlin.random.Random

/**
 * TẦNG QUYẾT ĐỊNH – tương đương IS35FtLd4IO trong app gốc.
 *
 * 1) Nhận diện trạng thái màn hình bằng các điểm dò màu trong cấu hình ("states").
 * 2) Chọn hành động cho trạng thái đó và ra lệnh cho TouchController.
 *
 * Khi cấu hình có khối "vision" (enabled), bot nhìn thấy bóng/cầu thủ qua VisionPipeline và
 * chạy theo bóng, đưa bóng về khung thành, sút/chuyền/tắc bóng theo khoảng cách.
 * Nếu không thấy bóng quá lâu (hoặc vision tắt) thì quay lại logic mẫu cũ (attack()/defend()):
 * chạy theo hướng tấn công và chuyền/sút theo nhịp ngẫu nhiên.
 */
class Brain(private val cfg: Config) {
    var state = "no_frame"
        private set

    /** Dòng ngắn về số đối tượng thấy được (hiện trên bong bóng để hiệu chỉnh). */
    var debug = ""
        private set

    private val vision: VisionPipeline? =
        if (cfg.vision.enabled) VisionPipeline(cfg.vision.forAttackAngle(cfg.attackAngle)) else null
    private var unseen = 0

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
        debug = ""
        val s = classify(f)
        if (s != state) {
            state = s
            nextAction = now + 300   // chờ một chút khi vừa đổi trạng thái
            vision?.reset()
            unseen = 0
        }

        val menuPoint = cfg.menuTaps[s]
        when {
            menuPoint != null -> {
                t.releaseAll()
                if (now - lastMenuTap > 1500) { t.tapAt(menuPoint); lastMenuTap = now }
            }
            s == "attacking" -> play(f, t, now, Phase.ATTACKING)
            s == "defending" -> play(f, t, now, Phase.DEFENDING)
            else -> t.releaseAll()   // không nhận ra màn hình -> buông tay, an toàn
        }
    }

    /** Dùng vision nếu thấy bóng + cầu thủ; mất dấu ngắn thì giữ lệnh cũ, mất lâu thì dùng logic mẫu. */
    private fun play(f: Frame?, t: TouchController, now: Long, phase: Phase) {
        val vp = vision
        if (vp != null && f != null) {
            val dec = vp.process(FrameSource(f), now, phase)
            val d = vp.lastDetections
            debug = "b${d?.ball?.size ?: 0} s${d?.self?.size ?: 0} o${d?.opponents?.size ?: 0}" +
                if (vp.lastBall != null && vp.lastMe != null) " ok" else " ?"
            if (vp.lastBall != null && vp.lastMe != null) {
                unseen = 0
                act(dec.angleDeg, dec.action, t, now, phase)
                return
            }
            unseen++
            if (unseen <= GRACE_FRAMES) return   // giữ nguyên lệnh trước đó một lúc
        } else {
            debug = ""
        }
        if (phase == Phase.ATTACKING) attack(t, now) else defend(t, now)
    }

    /** Biến quyết định của vision thành thao tác chạm. */
    private fun act(angleScreen: Float?, action: Action, t: TouchController, now: Long, phase: Phase) {
        if (angleScreen == null) {
            t.releaseJoystick()
        } else {
            // Vision: 0 = phải, 90 = XUỐNG (trục y màn hình). TouchController: 90 = LÊN.
            t.joystick((360f - angleScreen) % 360f, if (phase == Phase.ATTACKING) 1f else 0.9f)
        }
        t.hold("sprint", action == Action.SPRINT)
        t.hold("pressure", phase == Phase.DEFENDING)
        if (now >= nextAction) {
            when (action) {
                Action.SHOOT -> { t.tap("shoot", 220); nextAction = now + 700 }
                Action.PASS -> { t.tap("pass"); nextAction = now + 500 }
                Action.TACKLE -> { t.tap("tackle"); nextAction = now + 800 }
                else -> {}
            }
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

    private companion object {
        /** Số tick liên tiếp không thấy bóng/cầu thủ trước khi quay về logic mẫu (~0.6 s ở tick 60 ms). */
        const val GRACE_FRAMES = 10
    }
}
