package com.padbot.vision

import kotlin.math.hypot

enum class Phase { ATTACKING, DEFENDING }
enum class Action { NONE, PASS, SHOOT, SPRINT, TACKLE }

/** angleDeg = null nghĩa là thả joystick. */
data class Decision(val angleDeg: Float?, val action: Action)

/** Chọn cầu thủ đang điều khiển: theo mũi tên đánh dấu nếu có, nếu không lấy người gần bóng nhất. */
fun pickControlled(d: Detections, ball: BallState?): Blob? {
    if (d.self.isEmpty()) return null
    val a = d.aspect
    val m = d.marker.firstOrNull()
    if (m != null) {
        val c = d.self.minByOrNull { dist(it.x, it.y, m.x, m.y, a) } ?: return null
        return if (dist(c.x, c.y, m.x, m.y, a) <= 0.12f) c else null
    }
    if (ball == null) return null
    return d.self.minByOrNull { dist(it.x, it.y, ball.x, ball.y, a) }
}

class Steering(private val cfg: VisionConfig) {

    fun decide(phase: Phase, d: Detections, ball: BallState?, me: Blob?): Decision {
        if (me == null || ball == null) return Decision(null, Action.NONE)
        return if (phase == Phase.ATTACKING) attack(d, ball, me) else defend(d, ball, me)
    }

    private fun attack(d: Detections, ball: BallState, me: Blob): Decision {
        val a = d.aspect
        val toBall = dist(me.x, me.y, ball.x, ball.y, a)

        if (toBall > cfg.possessionDist) {
            val tx = ball.x + ball.vx * cfg.leadSeconds
            val ty = ball.y + ball.vy * cfg.leadSeconds
            val act = if (toBall > 0.15f) Action.SPRINT else Action.NONE
            return Decision(angleDeg(me.x, me.y, tx, ty, a), act)
        }

        // Có bóng: hướng về khung thành, đẩy lệch khỏi đối thủ ở gần.
        val gx = (cfg.goalX - me.x) * a
        val gy = cfg.goalY - me.y
        val gl = hypot(gx, gy).coerceAtLeast(1e-4f)
        val goalDir = Pair(gx / gl, gy / gl)
        var vx = goalDir.first
        var vy = goalDir.second
        var nearestOpp = Float.MAX_VALUE
        var oppAhead = false
        for (o in d.opponents) {
            val dd = dist(me.x, me.y, o.x, o.y, a)
            if (dd < nearestOpp) {
                nearestOpp = dd
                oppAhead = ((o.x - me.x) * a * goalDir.first + (o.y - me.y) * goalDir.second) > 0f
            }
            if (dd < cfg.avoidDist && dd > 1e-4f) {
                val w = 1.5f * (cfg.avoidDist - dd) / cfg.avoidDist
                vx += ((me.x - o.x) * a / dd) * w
                vy += ((me.y - o.y) / dd) * w
            }
        }
        val angle = angleOf(vx, vy)
        val action = when {
            gl <= cfg.shootDist -> Action.SHOOT
            nearestOpp < 0.08f && oppAhead -> Action.PASS
            else -> Action.SPRINT
        }
        return Decision(angle, action)
    }

    private fun defend(d: Detections, ball: BallState, me: Blob): Decision {
        val a = d.aspect
        val toBall = dist(me.x, me.y, ball.x, ball.y, a)
        val tx = ball.x + ball.vx * cfg.leadSeconds
        val ty = ball.y + ball.vy * cfg.leadSeconds
        val act = if (toBall <= cfg.tackleDist) Action.TACKLE else Action.SPRINT
        return Decision(angleDeg(me.x, me.y, tx, ty, a), act)
    }
}
