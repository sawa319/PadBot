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
    /** Hộp bao theo ô lưới. */
    val left: Int = 0,
    val top: Int = 0,
    val right: Int = 0,
    val bottom: Int = 0,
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
            val yn = y.toFloat() / h
            for (gx in 0 until gw) {
                val x = x0 + gx * step
                val xn = x.toFloat() / w
                val hidden = cfg.exclude.any { xn >= it.x0 && xn < it.x1 && yn >= it.y0 && yn < it.y1 }
                grid[gy * gw + gx] = if (hidden) HIDDEN else src.rgb(x, y)
            }
        }

        fun blobs(spec: ColorSpec) = findBlobs(spec, gw, gh, x0, y0, w, h)
        fun balls(spec: ColorSpec) = blobs(spec).filter {
            cfg.ballGrassRing <= 0f || grassRing(it, gw, gh, x0, y0, w, h) >= cfg.ballGrassRing
        }
        val marker = cfg.marker?.let { blobs(it) } ?: emptyList()
        val alt = cfg.ballAlt?.let { balls(it) } ?: emptyList()
        val self = blobs(cfg.self)

        return Detections(
            ball = alt.ifEmpty { balls(cfg.ball) },
            self = self,
            opponents = if (cfg.opponentByShape) {
                shapeOpponents(marker, gw, gh, x0, y0, w, h)
            } else {
                blobs(cfg.opponent)
            },
            marker = marker,
            width = w,
            height = h,
        )
    }

    private fun findBlobs(spec: ColorSpec, gw: Int, gh: Int, x0: Int, y0: Int, w: Int, h: Int): List<Blob> {
        val n = gw * gh
        val tr = (spec.rgb shr 16) and 0xFF
        val tg = (spec.rgb shr 8) and 0xFF
        val tb = spec.rgb and 0xFF
        for (i in 0 until n) {
            val c = grid[i]
            mask[i] = c != HIDDEN && abs(((c shr 16) and 0xFF) - tr) <= spec.tol &&
                abs(((c shr 8) and 0xFF) - tg) <= spec.tol &&
                abs((c and 0xFF) - tb) <= spec.tol
        }
        return components(spec.minArea, spec.maxArea, gw, gh, x0, y0, w, h)
    }

    private fun isGrass(c: Int): Boolean {
        val r = (c shr 16) and 0xFF
        val g = (c shr 8) and 0xFF
        return g > (c and 0xFF) + 20 && g >= r
    }

    private fun isRed(c: Int): Boolean {
        if (c == HIDDEN) return false
        val r = (c shr 16) and 0xFF
        return r >= 110 && r - ((c shr 8) and 0xFF) >= 60 && r - (c and 0xFF) >= 45
    }

    /** Cầu thủ không mặc đỏ: vùng không phải cỏ, co 1 ô để xoá vạch sân mảnh. */
    private fun shapeOpponents(
        marker: List<Blob>, gw: Int, gh: Int, x0: Int, y0: Int, w: Int, h: Int,
    ): List<Blob> {
        for (i in 0 until gw * gh) {
            val x = i % gw
            val y = i / gw
            var solid = x > 0 && y > 0 && x < gw - 1 && y < gh - 1
            if (solid) {
                loop@ for (dy in -1..1) for (dx in -1..1) {
                    val c = grid[i + dy * gw + dx]
                    if (c == HIDDEN || isGrass(c)) { solid = false; break@loop }
                }
            }
            mask[i] = solid
        }
        val a = w.toFloat() / h
        return components(cfg.opponent.minArea, cfg.opponent.maxArea, gw, gh, x0, y0, w, h).filter { b ->
            // Hộp bao của vùng, nới 1 ô để bù phần đã co
            var red = 0
            for (gy in maxOf(0, b.top - 1)..minOf(gh - 1, b.bottom + 1)) {
                for (gx in maxOf(0, b.left - 1)..minOf(gw - 1, b.right + 1)) {
                    if (isRed(grid[gy * gw + gx])) red++
                }
            }
            red < b.area * MAX_RED && marker.none { dist(it.x, it.y, b.x, b.y, a) < 0.03f }
        }
    }

    /** Tỉ lệ pixel cỏ trên viền cách vùng 2 ô: bóng nằm riêng trên sân thì gần 1. */
    private fun grassRing(b: Blob, gw: Int, gh: Int, x0: Int, y0: Int, w: Int, h: Int): Float {
        var total = 0
        var grass = 0
        for (gy in (b.top - 2)..(b.bottom + 2)) for (gx in (b.left - 2)..(b.right + 2)) {
            val edge = gy == b.top - 2 || gy == b.bottom + 2 || gx == b.left - 2 || gx == b.right + 2
            if (!edge || gx !in 0 until gw || gy !in 0 until gh) continue
            val c = grid[gy * gw + gx]
            if (c == HIDDEN) continue
            total++
            if (isGrass(c)) grass++
        }
        return if (total == 0) 0f else grass.toFloat() / total
    }

    private fun components(
        minArea: Int, maxArea: Int, gw: Int, gh: Int, x0: Int, y0: Int, w: Int, h: Int,
    ): List<Blob> {
        val step = cfg.step
        val n = gw * gh
        visited.fill(false, 0, n)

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
            if (count < minArea || count > maxArea) continue
            val bw = mxx - mnx + 1
            val bh = mxy - mny + 1
            out += Blob(
                x = (x0 + (sumX.toFloat() / count) * step + step / 2f) / w,
                y = (y0 + (sumY.toFloat() / count) * step + step / 2f) / h,
                area = count,
                aspect = min(bw, bh).toFloat() / max(bw, bh),
                fill = count.toFloat() / (bw * bh),
                left = mnx, top = mny, right = mxx, bottom = mxy,
            )
        }
        return out
    }

    private companion object {
        const val HIDDEN = -1
        const val MAX_RED = 0.4f
    }
}
