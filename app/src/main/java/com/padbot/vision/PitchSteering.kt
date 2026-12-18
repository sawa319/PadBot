package com.padbot.vision

import kotlin.math.hypot

/**
 * Ra quyết định trên toạ độ SÂN (mét) lấy từ minimap, không méo phối cảnh.
 * Joystick: góc 0 = phải, 90 = lên (về phía khung thành đối thủ) — trùng chiều minimap.
 * Decision.angleDeg trả theo quy ước màn hình (0 = phải, 90 = xuống) để Brain đổi chung một chỗ.
 */
class PitchSteering(private val cfg: MinimapConfig) {

    /** Pha chơi suy ra từ ai ở gần bóng nhất: đội nhà => tấn công; còn lại (đối thủ/bóng tự do) => phòng thủ. */
    fun phaseOf(p: Pitch): Phase = if (p.owner(cfg.looseM) == Owner.OURS) Phase.ATTACKING else Phase.DEFENDING

    fun decide(p: Pitch, phase: Phase): Decision {
        val me = p.me ?: return Decision(null, Action.NONE)
        return if (phase == Phase.ATTACKING) attack(p, me) else defend(p, me)
    }

    private fun screenAngle(dx: Float, dy: Float): Float = angleOf(dx, -dy)   // y sân hướng lên, y màn hình hướng xuống

    private fun attack(p: Pitch, me: Pt): Decision {
        val goal = Pt(p.widthM / 2f, p.lengthM)
        var vx = goal.x - me.x
        var vy = goal.y - me.y
        val gl = hypot(vx, vy).coerceAtLeast(1e-3f)
        vx /= gl; vy /= gl
        val goalDirX = vx
        val goalDirY = vy

        var nearestAhead = Float.MAX_VALUE
        for (o in p.opponents) {
            val d = p.dist(me, o)
            if (d < cfg.avoidM && d > 1e-3f) {
                val w = 1.8f * (cfg.avoidM - d) / cfg.avoidM
                vx += (me.x - o.x) / d * w
                vy += (me.y - o.y) / d * w
            }
            val ahead = (o.x - me.x) * goalDirX + (o.y - me.y) * goalDirY > 0f
            if (ahead && d < nearestAhead) nearestAhead = d
        }
        // Không chạy ra khỏi biên dọc.
        if (me.x < 4f) vx += 0.6f
        if (me.x > p.widthM - 4f) vx -= 0.6f

        if (gl <= cfg.shootM) return Decision(screenAngle(vx, vy), Action.SHOOT)

        if (nearestAhead < cfg.passM) {
            // Bị chắn phía trước: chuyền cho đồng đội ở xa hơn về phía khung thành và đang thoáng.
            val mate = p.ours
                .filter { it.y > me.y + 4f && p.dist(it, me) > 4f }
                .filter { m -> p.opponents.none { p.dist(it, m) < 5f } }
                .minByOrNull { p.dist(it, me) }
            if (mate != null) return Decision(screenAngle(mate.x - me.x, mate.y - me.y), Action.PASS)
        }
        return Decision(screenAngle(vx, vy), Action.SPRINT)
    }

    private fun defend(p: Pitch, me: Pt): Decision {
        val target = p.ball ?: p.opponents.minByOrNull { p.dist(me, it) } ?: return Decision(null, Action.NONE)
        val d = p.dist(me, target)

        // Có đồng đội gần bóng hơn hẳn thì đổi người điều khiển.
        val mate = p.ours.minByOrNull { p.dist(it, target) }
        if (mate != null && d > 8f && p.dist(mate, target) + 5f < d) {
            return Decision(screenAngle(target.x - me.x, target.y - me.y), Action.SWITCH)
        }
        val act = if (d <= cfg.tackleM) Action.TACKLE else Action.SPRINT
        return Decision(screenAngle(target.x - me.x, target.y - me.y), act)
    }
}
