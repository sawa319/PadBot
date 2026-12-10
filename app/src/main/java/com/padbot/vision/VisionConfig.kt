package com.padbot.vision

import org.json.JSONObject

/** Vùng tìm kiếm chuẩn hóa 0..1 (loại bỏ thanh HUD, điểm số...). */
data class Roi(val x0: Float, val y0: Float, val x1: Float, val y1: Float)

/** Một lớp đối tượng nhận diện theo màu. Diện tích tính theo số ô lưới sau khi lấy mẫu `step`. */
data class ColorSpec(val rgb: Int, val tol: Int, val minArea: Int, val maxArea: Int)

/**
 * Lưu ý: PadBot chụp ở NỬA độ phân giải (xem CaptureService), nên mặc định step = 2
 * và diện tích bóng rất nhỏ. Mọi giá trị màu/kích thước ở đây là ước lượng, cần hiệu chỉnh.
 */
data class VisionConfig(
    val enabled: Boolean = true,
    val step: Int = 2,
    val roi: Roi = Roi(0f, 0.12f, 1f, 1f),
    val ball: ColorSpec = ColorSpec(0xFFFFFF, 40, 2, 30),
    val self: ColorSpec = ColorSpec(0x1E3CDC, 50, 6, 150),
    val opponent: ColorSpec = ColorSpec(0xD22828, 50, 6, 150),
    /** Màu mũi tên/vòng đánh dấu cầu thủ đang điều khiển; null = dùng người gần bóng nhất. */
    val marker: ColorSpec? = null,
    /** Khung thành đối phương khi tấn công sang PHẢI (chuẩn hóa). Brain tự lật nếu attackAngle hướng trái. */
    val goalX: Float = 0.97f,
    val goalY: Float = 0.50f,
    val possessionDist: Float = 0.055f,
    val avoidDist: Float = 0.12f,
    val shootDist: Float = 0.28f,
    val tackleDist: Float = 0.07f,
    val leadSeconds: Float = 0.25f,
    val maxLostFrames: Int = 8,
    /** Màu bóng thứ hai (một số trận dùng bóng cam); nếu thấy thì được ưu tiên hơn `ball`. */
    val ballAlt: ColorSpec? = null,
    /** Tỉ lệ tối thiểu pixel cỏ bao quanh một ứng viên bóng (0 = không lọc). */
    val ballGrassRing: Float = 0f,
    /** true = đối thủ là mọi cầu thủ không mặc đỏ (tách khỏi nền cỏ), bỏ qua `opponent.color`. */
    val opponentByShape: Boolean = false,
    /** Các vùng HUD bị bỏ qua (joystick, nút, minimap...). */
    val exclude: List<Roi> = emptyList(),
) {
    /** Lật khung thành sang trái khi hướng tấn công (độ, 0 = phải, 180 = trái) quay về bên trái. */
    fun forAttackAngle(attackAngleDeg: Float): VisionConfig =
        if (Math.cos(Math.toRadians(attackAngleDeg.toDouble())) < 0.0) copy(goalX = 1f - goalX) else this

    companion object {
        /** Không có khối "vision" trong JSON => tắt, giữ nguyên hành vi cũ của PadBot. */
        fun fromJson(root: JSONObject): VisionConfig {
            val v = root.optJSONObject("vision") ?: return VisionConfig(enabled = false)
            val d = VisionConfig()
            fun spec(key: String, def: ColorSpec?): ColorSpec? {
                val o = v.optJSONObject(key) ?: return def
                return ColorSpec(
                    parseHex(o.optString("color", "#000000")),
                    o.optInt("tol", def?.tol ?: 40),
                    o.optInt("minArea", def?.minArea ?: 2),
                    o.optInt("maxArea", def?.maxArea ?: 200),
                )
            }
            val r = v.optJSONObject("roi")
            val goal = v.optJSONObject("goal")
            val ex = v.optJSONArray("exclude")
            val exclude = (0 until (ex?.length() ?: 0)).map { i ->
                val e = ex!!.getJSONObject(i)
                Roi(
                    e.getDouble("x0").toFloat(), e.getDouble("y0").toFloat(),
                    e.getDouble("x1").toFloat(), e.getDouble("y1").toFloat(),
                )
            }
            return VisionConfig(
                ballAlt = spec("ballAlt", null),
                ballGrassRing = v.optDouble("ballGrassRing", 0.0).toFloat(),
                opponentByShape = v.optBoolean("opponentByShape", false),
                exclude = exclude,
                enabled = v.optBoolean("enabled", true),
                step = v.optInt("step", d.step).coerceAtLeast(1),
                roi = if (r == null) d.roi else Roi(
                    r.optDouble("x0", 0.0).toFloat(), r.optDouble("y0", 0.12).toFloat(),
                    r.optDouble("x1", 1.0).toFloat(), r.optDouble("y1", 1.0).toFloat(),
                ),
                ball = spec("ball", d.ball)!!,
                self = spec("self", d.self)!!,
                opponent = spec("opponent", d.opponent)!!,
                marker = spec("marker", null),
                goalX = goal?.optDouble("x", d.goalX.toDouble())?.toFloat() ?: d.goalX,
                goalY = goal?.optDouble("y", d.goalY.toDouble())?.toFloat() ?: d.goalY,
                possessionDist = v.optDouble("possessionDist", d.possessionDist.toDouble()).toFloat(),
                avoidDist = v.optDouble("avoidDist", d.avoidDist.toDouble()).toFloat(),
                shootDist = v.optDouble("shootDist", d.shootDist.toDouble()).toFloat(),
                tackleDist = v.optDouble("tackleDist", d.tackleDist.toDouble()).toFloat(),
                leadSeconds = v.optDouble("leadSeconds", d.leadSeconds.toDouble()).toFloat(),
                maxLostFrames = v.optInt("maxLostFrames", d.maxLostFrames),
            )
        }

        fun parseHex(s: String): Int = s.trim().removePrefix("#").toLong(16).toInt() and 0xFFFFFF
    }
}
