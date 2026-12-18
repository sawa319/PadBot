package app.autotap.core

import kotlin.math.sqrt

/** Khung hình ARGB (Bitmap.getPixels): px[y*w+x] */
class Frame(val w: Int, val h: Int, val px: IntArray) {
    /** Ảnh tích phân của (R²+G²+B²), dùng để biết nhanh năng lượng của mọi cửa sổ. */
    val integral: LongArray by lazy {
        val W = w + 1
        val I = LongArray(W * (h + 1))
        for (y in 0 until h) {
            var row = 0L
            for (x in 0 until w) {
                val p = px[y * w + x]
                val r = (p shr 16) and 255; val g = (p shr 8) and 255; val b = p and 255
                row += r * r + g * g + b * b
                I[(y + 1) * W + x + 1] = I[y * W + x + 1] + row
            }
        }
        I
    }
}

class Hit(val diff: Double, val x: Int, val y: Int)

/**
 * So khớp mẫu kiểu TM_SQDIFF_NORMED (như OpenCV) trên 3 kênh RGB.
 * diff = 0 là giống hệt; càng lớn càng khác (đơn vị %). Tối đa trả về 100.
 * Vùng tìm lớn: quét thưa (bước 2, lấy mẫu thưa), giữ 6 ứng viên tốt nhất rồi tinh chỉnh từng điểm.
 */
object Matcher {
    private const val K = 6

    private class Ctx(val f: Frame, val t: Frame, val s: Int) {
        val st: Long
        val scale: Double
        init {
            val n = t.w * t.h
            val samples = ((t.w + s - 1) / s) * ((t.h + s - 1) / s)
            scale = samples.toDouble() / n
            var e = 0L
            var y = 0
            while (y < t.h) {
                var x = 0
                while (x < t.w) {
                    val b = t.px[y * t.w + x]
                    val r = (b shr 16) and 255; val g = (b shr 8) and 255; val bl = b and 255
                    e += r * r + g * g + bl * bl
                    x += s
                }
                y += s
            }
            st = e
        }

        fun energy(x: Int, y: Int): Long {
            val I = f.integral
            val W = f.w + 1
            return ((I[(y + t.h) * W + x + t.w] - I[y * W + x + t.w] - I[(y + t.h) * W + x] + I[y * W + x]) * scale).toLong()
        }

        /** diff chuẩn hoá; +INF nếu chắc chắn không tốt hơn limitRatio. */
        fun diff(ox: Int, oy: Int, limitRatio: Double): Double {
            val sf = energy(ox, oy)
            val flat = st == 0L || sf == 0L
            val den = sqrt(st.toDouble() * sf.toDouble())
            val limit = if (flat) Double.MAX_VALUE else limitRatio * den
            var num = 0L
            var y = 0
            while (y < t.h) {
                val fr = (oy + y) * f.w + ox
                val tr = y * t.w
                var x = 0
                while (x < t.w) {
                    val a = f.px[fr + x]
                    val b = t.px[tr + x]
                    val dr = ((a shr 16) and 255) - ((b shr 16) and 255)
                    val dg = ((a shr 8) and 255) - ((b shr 8) and 255)
                    val db = (a and 255) - (b and 255)
                    num += dr * dr + dg * dg + db * db
                    x += s
                }
                if (num >= limit) return Double.POSITIVE_INFINITY
                y += s
            }
            return if (flat) (if (num == 0L) 0.0 else 1.0) else num / den
        }
    }

    /** Tìm vị trí góc trên-trái của mẫu t trong khoảng [x0..x1] x [y0..y1] (đã tính cả kích thước mẫu). */
    @Suppress("UNUSED_PARAMETER")
    fun best(f: Frame, t: Frame, x0: Int, y0: Int, x1: Int, y1: Int, coarse: Boolean = false): Hit? {
        val xs = maxOf(0, x0)
        val ys = maxOf(0, y0)
        val xe = minOf(x1, f.w - t.w)
        val ye = minOf(y1, f.h - t.h)
        if (t.w <= 0 || t.h <= 0 || xe < xs || ye < ys) return null
        val n = t.w * t.h
        val sFull = when {
            n <= 1600 -> 1
            n <= 12000 -> 2
            n <= 40000 -> 3
            else -> 4
        }
        val full = Ctx(f, t, sFull)
        var bd = 1.0
        var bx = xs
        var by = ys
        var found = false
        val positions = (xe - xs + 1).toLong() * (ye - ys + 1)

        if (positions <= 4000) {
            for (y in ys..ye) for (x in xs..xe) {
                val d = full.diff(x, y, bd)
                if (d < bd) { bd = d; bx = x; by = y; found = true }
            }
        } else {
            val c1 = Ctx(f, t, maxOf(2, sFull))
            val kd = DoubleArray(K) { 1.0 }
            val kx = IntArray(K)
            val ky = IntArray(K)
            var y = ys
            while (y <= ye) {
                var x = xs
                while (x <= xe) {
                    val d = c1.diff(x, y, kd[K - 1])
                    if (d < kd[K - 1]) {
                        var i = K - 1
                        while (i > 0 && kd[i - 1] > d) { kd[i] = kd[i - 1]; kx[i] = kx[i - 1]; ky[i] = ky[i - 1]; i-- }
                        kd[i] = d; kx[i] = x; ky[i] = y
                    }
                    x += 2
                }
                y += 2
            }
            for (i in 0 until K) {
                if (kd[i] >= 1.0) break
                for (yy in maxOf(ys, ky[i] - 1)..minOf(ye, ky[i] + 1)) {
                    for (xx in maxOf(xs, kx[i] - 1)..minOf(xe, kx[i] + 1)) {
                        val d = full.diff(xx, yy, bd)
                        if (d < bd) { bd = d; bx = xx; by = yy; found = true }
                    }
                }
            }
        }
        return Hit(if (found) bd * 100.0 else 100.0, bx, by)
    }
}
