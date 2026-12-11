package com.padbot.vision

import kotlin.math.max

/**
 * Đọc minimap: nhìn từ trên xuống, khung thành đối phương luôn ở trên.
 * `pitch` = đường biên sân trên minimap (chuẩn hoá theo màn hình).
 * `tuning` dùng đơn vị "chiều dài sân minimap" cho mọi khoảng cách.
 */
data class MinimapConfig(
    val pitch: Roi,
    val tuning: VisionConfig = VisionConfig(
        goalX = 0.5f, goalY = 0f,
        possessionDist = 0.035f, avoidDist = 0.09f, shootDist = 0.18f,
        tackleDist = 0.04f, leadSeconds = 0.2f,
    ),
)

data class MinimapResult(val phase: Phase, val decision: Decision)

class Minimap(private val cfg: MinimapConfig) {
    private val tracker = BallTracker(cfg.tuning)
    private val steering = Steering(cfg.tuning)
    private var lastMs = -1L

    var lastDetections: Detections? = null; private set

    fun reset() { tracker.reset(); lastMs = -1L }

    /** Toạ độ trả về chuẩn hoá 0..1 trong sân minimap; `marker` = cầu thủ đang điều khiển (viền đen). */
    fun detect(src: PixelSource): Detections {
        val x0 = (cfg.pitch.x0 * src.width).toInt().coerceIn(0, src.width - 1)
        val y0 = (cfg.pitch.y0 * src.height).toInt().coerceIn(0, src.height - 1)
        val w = ((cfg.pitch.x1 * src.width).toInt().coerceIn(x0 + 1, src.width)) - x0
        val h = ((cfg.pitch.y1 * src.height).toInt().coerceIn(y0 + 1, src.height)) - y0
        val px = IntArray(w * h) { src.rgb(x0 + it % w, y0 + it / w) }

        var darkN = 0
        var darkX = 0f
        var darkY = 0f
        for (i in px.indices) {
            if (maxChannel(px[i]) <= 65) { darkN++; darkX += i % w; darkY += i / w }
        }
        val marker = if (darkN >= 5) {
            listOf(Blob((darkX / darkN + 0.5f) / w, (darkY / darkN + 0.5f) / h, darkN, 1f, 1f))
        } else emptyList()

        return Detections(
            ball = blobs(px, w, h, 3, ::isBall),
            self = blobs(px, w, h, 8, ::isRed),
            opponents = blobs(px, w, h, 8, ::isOpponent),
            marker = marker,
            width = w,
            height = h,
        )
    }

    /** null = không thấy bóng hoặc không biết đang điều khiển ai. */
    fun process(src: PixelSource, nowMs: Long, pressureVisible: Boolean): MinimapResult? {
        val dt = if (lastMs < 0) 0.06f else (nowMs - lastMs) / 1000f
        lastMs = nowMs
        val d = detect(src)
        lastDetections = d
        val ball = tracker.update(d.ball, d.aspect, dt) ?: return null
        val me = d.marker.firstOrNull() ?: pickControlled(d, ball) ?: return null

        fun toBall(b: Blob) = dist(b.x, b.y, ball.x, ball.y, d.aspect)
        val mine = toBall(me)
        val theirs = d.opponents.minOfOrNull { toBall(it) } ?: Float.MAX_VALUE
        val ours = minOf(mine, d.self.minOfOrNull { toBall(it) } ?: Float.MAX_VALUE)
        val iHaveBall = mine <= cfg.tuning.possessionDist && mine <= theirs
        // Chữ PRESSURE là bằng chứng chắc chắn đang mất bóng; không thấy thì suy từ minimap.
        val phase = when {
            pressureVisible -> Phase.DEFENDING
            iHaveBall || ours <= theirs -> Phase.ATTACKING
            else -> Phase.DEFENDING
        }
        return MinimapResult(phase, steering.decide(phase, d, ball, me))
    }

    private fun blobs(px: IntArray, w: Int, h: Int, minArea: Int, match: (Int) -> Boolean): List<Blob> {
        val left = BooleanArray(px.size) { match(px[it]) }
        val stack = IntArray(px.size)
        val out = ArrayList<Blob>()
        for (start in px.indices) {
            if (!left[start]) continue
            left[start] = false
            var sp = 0
            stack[sp++] = start
            var n = 0
            var sx = 0f
            var sy = 0f
            var mnx = w; var mxx = 0; var mny = h; var mxy = 0
            fun push(j: Int) { if (left[j]) { left[j] = false; stack[sp++] = j } }
            while (sp > 0) {
                val i = stack[--sp]
                val x = i % w
                val y = i / w
                n++; sx += x; sy += y
                mnx = minOf(mnx, x); mxx = max(mxx, x); mny = minOf(mny, y); mxy = max(mxy, y)
                if (x > 0) push(i - 1)
                if (x < w - 1) push(i + 1)
                if (y > 0) push(i - w)
                if (y < h - 1) push(i + w)
            }
            if (n < minArea) continue
            val bw = mxx - mnx + 1
            val bh = mxy - mny + 1
            out += Blob(
                (sx / n + 0.5f) / w, (sy / n + 0.5f) / h, n,
                minOf(bw, bh).toFloat() / max(bw, bh), n.toFloat() / (bw * bh),
            )
        }
        return out
    }

    private fun r(c: Int) = (c shr 16) and 0xFF
    private fun g(c: Int) = (c shr 8) and 0xFF
    private fun b(c: Int) = c and 0xFF
    private fun maxChannel(c: Int) = max(r(c), max(g(c), b(c)))

    private fun isGrass(c: Int) = g(c) > b(c) + 20 && g(c) >= r(c)
    private fun isRed(c: Int) = r(c) >= 110 && r(c) - g(c) >= 70 && r(c) - b(c) >= 60

    /** Bóng trắng, hoặc hồng khi bóng đè lên icon đỏ của người đang giữ bóng. */
    private fun isBall(c: Int) = r(c) >= 190 && g(c) >= 105 && b(c) >= 105 &&
        (minOf(g(c), b(c)) >= 200 || r(c) - g(c) >= 30)

    private fun isOpponent(c: Int) =
        !isGrass(c) && !isRed(c) && !isBall(c) && maxChannel(c) >= 140
}
