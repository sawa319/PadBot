package com.padbot.vision

/** Nguồn điểm ảnh trừu tượng để Detector không phụ thuộc Android (dễ unit test). */
interface PixelSource {
    val width: Int
    val height: Int
    /** Màu 0xRRGGBB tại pixel (x, y); toạ độ đã nằm trong [0,width) x [0,height). */
    fun rgb(x: Int, y: Int): Int
}

/** Nguồn từ mảng ARGB (ví dụ Bitmap.getPixels hoặc khung giả lập trong test). */
class IntArraySource(
    private val px: IntArray,
    override val width: Int,
    override val height: Int,
) : PixelSource {
    override fun rgb(x: Int, y: Int): Int = px[y * width + x] and 0xFFFFFF
}
