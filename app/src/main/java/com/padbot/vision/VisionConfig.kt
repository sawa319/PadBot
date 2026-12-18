package com.padbot.vision

import org.json.JSONObject

/** Vùng tìm kiếm chuẩn hóa 0..1 (loại bỏ thanh HUD, điểm số...). */
data class Roi(val x0: Float, val y0: Float, val x1: Float, val y1: Float)

/**
 * Một lớp đối tượng nhận diện theo màu. Diện tích tính theo số ô lưới sau khi lấy mẫu `step`.
 * - minFill: tỉ lệ lấp đầy hộp bao tối thiểu (loại mảnh vụn rỗng).
 * - minAspect: min(rộng,cao)/max(rộng,cao) tối thiểu (loại vạch sân mảnh và dài).
 * - merge: gộp các mảnh cùng lớp cách nhau dưới khoảng này (đơn vị chiều cao màn hình),
 *   dùng khi một cầu thủ bị vỡ thành nhiều mảnh vì áo có sọc/bóng đổ.
 */
data class ColorSpec(
    val rgb: Int,
    val tol: Int,
    val minArea: Int,
    val maxArea: Int,
    val minFill: Float = 0f,
    val minAspect: Float = 0f,
    val merge: Float = 0f,
)

/**
 * Đọc minimap: biểu tượng áo đỏ (đội nhà), áo xám (đối thủ), áo đỏ viền đen (đang điều khiển), chấm trắng (bóng).
 * `rect` là vùng quét; `pitchRect` là khung sân thật (vạch biên) dùng để đổi sang mét.
 */
data class MinimapConfig(
    val enabled: Boolean = false,
    val rect: Roi = Roi(0.4481f, 0.6631f, 0.5521f, 0.9297f),
    val pitchRect: Roi = Roi(0.45f, 0.6667f, 0.549f, 0.9259f),
    val pitchWidthM: Float = 68f,
    val pitchLengthM: Float = 105f,
    val ours: ColorSpec = ColorSpec(0xD00A10, 45, 8, 45),
    val opponent: ColorSpec = ColorSpec(0xA8ACB6, 22, 8, 45),
    val ball: ColorSpec = ColorSpec(0xE0E1E4, 30, 2, 30),
    /** Diện tích một biểu tượng (pixel) để tách hai biểu tượng chồng nhau. */
    val oursUnitArea: Float = 22f,
    val opponentUnitArea: Float = 17f,
    /** Điểm tối hơn ngưỡng này coi là viền đen của cầu thủ đang điều khiển. */
    val outlineMax: Int = 70,
    val outlineMinPixels: Int = 5,
    /** Bóng cách mọi cầu thủ xa hơn mức này (mét) thì coi là bóng tự do. */
    val looseM: Float = 10f,
    val avoidM: Float = 9f,
    val shootM: Float = 28f,
    val tackleM: Float = 3f,
    val passM: Float = 6f,
)

/**
 * Lưu ý: PadBot chụp ở NỬA độ phân giải (xem CaptureService), nên mặc định step = 2
 * và diện tích bóng rất nhỏ. Mọi giá trị màu/kích thước ở đây là ước lượng, cần hiệu chỉnh.
 */
data class VisionConfig(
    val enabled: Boolean = true,
    val step: Int = 2,
    val roi: Roi = Roi(0f, 0.12f, 1f, 1f),
    /** Các vùng bỏ qua trong ROI: nút bấm, joystick, minimap, thanh tên cầu thủ... */
    val exclude: List<Roi> = emptyList(),
    /** false = không dò bóng (khi màu bóng trùng vạch sân/áo thì dò bằng màu không đáng tin). */
    val useBall: Boolean = true,
    /** Pha chơi khi chưa nhận biết được có bóng hay không: "attacking" hoặc "defending". */
    val defaultPhase: String = "attacking",
    val minimap: MinimapConfig = MinimapConfig(),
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
                    o.optDouble("minFill", (def?.minFill ?: 0f).toDouble()).toFloat(),
                    o.optDouble("minAspect", (def?.minAspect ?: 0f).toDouble()).toFloat(),
                    o.optDouble("merge", (def?.merge ?: 0f).toDouble()).toFloat(),
                )
            }
            val r = v.optJSONObject("roi")
            val mm = parseMinimap(v.optJSONObject("minimap"))
            val goal = v.optJSONObject("goal")
            val ex = ArrayList<Roi>()
            v.optJSONArray("exclude")?.let { arr ->
                for (i in 0 until arr.length()) {
                    val e = arr.getJSONObject(i)
                    ex += Roi(
                        e.getDouble("x0").toFloat(), e.getDouble("y0").toFloat(),
                        e.getDouble("x1").toFloat(), e.getDouble("y1").toFloat(),
                    )
                }
            }
            return VisionConfig(
                enabled = v.optBoolean("enabled", true),
                step = v.optInt("step", d.step).coerceAtLeast(1),
                roi = if (r == null) d.roi else Roi(
                    r.optDouble("x0", 0.0).toFloat(), r.optDouble("y0", 0.12).toFloat(),
                    r.optDouble("x1", 1.0).toFloat(), r.optDouble("y1", 1.0).toFloat(),
                ),
                exclude = ex,
                useBall = v.optBoolean("useBall", true),
                defaultPhase = v.optString("defaultPhase", d.defaultPhase),
                minimap = mm,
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

        private fun roi(o: JSONObject?, def: Roi) = if (o == null) def else Roi(
            o.optDouble("x0", def.x0.toDouble()).toFloat(), o.optDouble("y0", def.y0.toDouble()).toFloat(),
            o.optDouble("x1", def.x1.toDouble()).toFloat(), o.optDouble("y1", def.y1.toDouble()).toFloat(),
        )

        private fun colorSpec(o: JSONObject?, def: ColorSpec) = if (o == null) def else ColorSpec(
            parseHex(o.optString("color", "#000000")),
            o.optInt("tol", def.tol), o.optInt("minArea", def.minArea), o.optInt("maxArea", def.maxArea),
        )

        private fun parseMinimap(o: JSONObject?): MinimapConfig {
            val d = MinimapConfig()
            if (o == null) return d
            val pitch = o.optJSONObject("pitchSize")
            return MinimapConfig(
                enabled = o.optBoolean("enabled", true),
                rect = roi(o.optJSONObject("rect"), d.rect),
                pitchRect = roi(o.optJSONObject("pitchRect"), d.pitchRect),
                pitchWidthM = pitch?.optDouble("width", d.pitchWidthM.toDouble())?.toFloat() ?: d.pitchWidthM,
                pitchLengthM = pitch?.optDouble("length", d.pitchLengthM.toDouble())?.toFloat() ?: d.pitchLengthM,
                ours = colorSpec(o.optJSONObject("ours"), d.ours),
                opponent = colorSpec(o.optJSONObject("opponent"), d.opponent),
                ball = colorSpec(o.optJSONObject("ball"), d.ball),
                oursUnitArea = o.optDouble("oursUnitArea", d.oursUnitArea.toDouble()).toFloat(),
                opponentUnitArea = o.optDouble("opponentUnitArea", d.opponentUnitArea.toDouble()).toFloat(),
                outlineMax = o.optInt("outlineMax", d.outlineMax),
                outlineMinPixels = o.optInt("outlineMinPixels", d.outlineMinPixels),
                looseM = o.optDouble("looseM", d.looseM.toDouble()).toFloat(),
                avoidM = o.optDouble("avoidM", d.avoidM.toDouble()).toFloat(),
                shootM = o.optDouble("shootM", d.shootM.toDouble()).toFloat(),
                tackleM = o.optDouble("tackleM", d.tackleM.toDouble()).toFloat(),
                passM = o.optDouble("passM", d.passM.toDouble()).toFloat(),
            )
        }

        fun parseHex(s: String): Int = s.trim().removePrefix("#").toLong(16).toInt() and 0xFFFFFF
    }
}
