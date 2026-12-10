package com.padbot.vision

import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/** Tọa độ x,y chuẩn hóa 0..1 theo toàn khung hình. */
data class Blob(
    val x: Float,
    val y: Float,
    val area: Int,
    /** min(w,h)/max(w,h) của hộp bao: bóng gần 1. */
    val aspect: Float,
    /** area / (w*h): đĩa tròn ~0.78. */
    val fill: Float,
)

data class Detections(
    val ball: List<Blob>,
    val self: List<Blob>,
    val opponents: List<Blob>,
    val marker: List<Blob>,
    val width: Int,
    val height: Int,
) {
    val aspect: Float get() = width.toFloat() / height
}

/**
 * Tách đối tượng theo màu bằng connected-components trên lưới đã giảm mẫu.
 * Lấy mẫu MỘT lần cho cả bốn lớp, tái sử dụng bộ đệm để không gây GC ở tick 60 ms.
 */
class Detector(private val cfg: VisionConfig) {
    private var grid = IntArray(0)
    private var mask = BooleanArray(0)
    private var visited = BooleanArray(0)
    private var stack = IntArray(0)

    fun detect(src: PixelSource): Detections {
        val w = src.width
        val h = src.height
        val step = cfg.step
        val x0 = (cfg.roi.x0 * w).toInt().coerceIn(0, w - 1)
        val y0 = (cfg.roi.y0 * h).toInt().coerceIn(0, h - 1)
        val x1 = (cfg.roi.x1 * w).toInt().coerceIn(x0 + 1, w)
        val y1 = (cfg.roi.y1 * h).toInt().coerceIn(y0 + 1, h)
        val gw = (x1 - x0) / step
        val gh = (y1 - y0) / step
        if (gw <= 0 || gh <= 0) return Detections(emptyList(), emptyList(), emptyList(), emptyList(), w, h)

        val n = gw * gh
        if (grid.size < n) {
            grid = IntArray(n); mask = BooleanArray(n); visited = BooleanArray(n); stack = IntArray(n)
        }
        for (gy in 0 until gh) {
            val y = y0 + gy * step
            for (gx in 0 until gw) grid[gy * gw + gx] = src.rgb(x0 + gx * step, y)
        }

        fun blobs(spec: ColorSpec) = findBlobs(spec, gw, gh, x0, y0, w, h)
        return Detections(
            ball = blobs(cfg.ball),
            self = blobs(cfg.self),
            opponents = blobs(cfg.opponent),
            marker = cfg.marker?.let { blobs(it) } ?: emptyList(),
            width = w,
            height = h,
        )
    }

    private fun findBlobs(spec: ColorSpec, gw: Int, gh: Int, x0: Int, y0: Int, w: Int, h: Int): List<Blob> {
        val step = cfg.step
        val n = gw * gh
        val tr = (spec.rgb shr 16) and 0xFF
        val tg = (spec.rgb shr 8) and 0xFF
        val tb = spec.rgb and 0xFF
        for (i in 0 until n) {
            val c = grid[i]
            mask[i] = abs(((c shr 16) and 0xFF) - tr) <= spec.tol &&
                abs(((c shr 8) and 0xFF) - tg) <= spec.tol &&
                abs((c and 0xFF) - tb) <= spec.tol
            visited[i] = false
        }

        val out = ArrayList<Blob>()
        for (start in 0 until n) {
            if (!mask[start] || visited[start]) continue
            var sp = 0
            stack[sp++] = start
            visited[start] = true
            var count = 0
            var sumX = 0L
            var sumY = 0L
            var mnx = Int.MAX_VALUE; var mxx = -1
            var mny = Int.MAX_VALUE; var mxy = -1
            while (sp > 0) {
                val i = stack[--sp]
                val x = i % gw
                val y = i / gw
                count++; sumX += x; sumY += y
                mnx = min(mnx, x); mxx = max(mxx, x)
                mny = min(mny, y); mxy = max(mxy, y)
                if (x + 1 < gw) { val j = i + 1; if (mask[j] && !visited[j]) { visited[j] = true; stack[sp++] = j } }
                if (x > 0) { val j = i - 1; if (mask[j] && !visited[j]) { visited[j] = true; stack[sp++] = j } }
                if (y + 1 < gh) { val j = i + gw; if (mask[j] && !visited[j]) { visited[j] = true; stack[sp++] = j } }
                if (y > 0) { val j = i - gw; if (mask[j] && !visited[j]) { visited[j] = true; stack[sp++] = j } }
            }
            if (count < spec.minArea || count > spec.maxArea) continue
            val bw = mxx - mnx + 1
            val bh = mxy - mny + 1
            out += Blob(
                x = (x0 + (sumX.toFloat() / count) * step + step / 2f) / w,
                y = (y0 + (sumY.toFloat() / count) * step + step / 2f) / h,
                area = count,
                aspect = min(bw, bh).toFloat() / max(bw, bh),
                fill = count.toFloat() / (bw * bh),
            )
        }
        return out
    }
}
