package com.padbot.vision

data class BallState(
    val x: Float,
    val y: Float,
    /** Vận tốc theo đơn vị chuẩn hóa / giây (x theo chiều rộng, y theo chiều cao). */
    val vx: Float,
    val vy: Float,
    /** false = đang dự đoán do mất dấu vài khung. */
    val visible: Boolean,
)

/**
 * Theo dõi bóng qua nhiều khung: chọn ứng viên tròn nhất, ghép với vị trí dự đoán,
 * làm mượt và giữ quỹ đạo vài khung khi bóng bị che.
 */
class BallTracker(private val cfg: VisionConfig) {
    private var has = false
    private var x = 0f
    private var y = 0f
    private var vx = 0f
    private var vy = 0f
    private var lost = 0

    fun reset() { has = false; lost = 0 }

    fun update(candidates: List<Blob>, aspect: Float, dtSec: Float): BallState? {
        val dt = dtSec.coerceIn(0.001f, 0.5f)
        val round = candidates.filter { it.aspect >= 0.5f && it.fill >= 0.45f }
        val pool = if (round.isNotEmpty()) round else candidates

        if (!has) {
            val first = pool.maxByOrNull { it.fill * it.aspect } ?: return null
            x = first.x; y = first.y; vx = 0f; vy = 0f; lost = 0; has = true
            return BallState(x, y, vx, vy, true)
        }

        val px = x + vx * dt
        val py = y + vy * dt
        val best = pool.minByOrNull { dist(it.x, it.y, px, py, aspect) }
        if (best != null && dist(best.x, best.y, px, py, aspect) <= GATE) {
            val nx = px + (best.x - px) * 0.7f
            val ny = py + (best.y - py) * 0.7f
            val mvx = (nx - x) / dt
            val mvy = (ny - y) / dt
            vx = vx * 0.5f + mvx * 0.5f
            vy = vy * 0.5f + mvy * 0.5f
            x = nx; y = ny; lost = 0
            return BallState(x, y, vx, vy, true)
        }

        lost++
        if (lost > cfg.maxLostFrames) { has = false; return null }
        x = px.coerceIn(0f, 1f); y = py.coerceIn(0f, 1f)
        vx *= 0.8f; vy *= 0.8f
        return BallState(x, y, vx, vy, false)
    }

    private companion object { const val GATE = 0.15f }
}
