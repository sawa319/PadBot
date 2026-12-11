package com.padbot

import android.content.Context
import android.graphics.Color
import com.padbot.vision.MinimapConfig
import com.padbot.vision.Roi
import com.padbot.vision.VisionConfig
import org.json.JSONObject
import java.io.File

/** Điểm chuẩn hoá 0..1 trên màn hình ngang. */
data class P(val x: Float, val y: Float)

/** Một điểm dò màu: pixel (x,y) phải gần màu [color] trong sai số [tol] (mỗi kênh R/G/B). */
data class Probe(val x: Float, val y: Float, val color: Int, val tol: Int)

class Config(
    val tickMs: Long,
    val joystick: P,
    val joyRadius: Float,          // bán kính joystick, tính theo tỉ lệ chiều cao màn hình
    val attackAngle: Float,        // hướng tấn công (độ): 0 = sang phải, 180 = sang trái
    val buttons: Map<String, P>,
    val states: LinkedHashMap<String, List<Probe>>, // thứ tự = độ ưu tiên khi nhận diện
    val menuTaps: Map<String, P>,  // trạng thái menu -> điểm cần bấm
    val vision: VisionConfig = VisionConfig(enabled = false), // nhận diện bóng/cầu thủ
    val minimap: MinimapConfig? = null, // null = không đọc minimap
) {
    companion object {
        private const val FILE = "layout.json"

        fun defaultText(ctx: Context): String =
            ctx.assets.open(FILE).bufferedReader().use { it.readText() }

        fun loadText(ctx: Context): String {
            val f = File(ctx.filesDir, FILE)
            return if (f.exists()) f.readText() else defaultText(ctx)
        }

        fun load(ctx: Context): Config = parse(loadText(ctx))

        /** Kiểm tra hợp lệ trước khi ghi, ném lỗi nếu JSON sai. */
        fun save(ctx: Context, text: String) {
            parse(text)
            File(ctx.filesDir, FILE).writeText(text)
        }

        fun reset(ctx: Context) {
            File(ctx.filesDir, FILE).delete()
        }

        private fun point(o: JSONObject) =
            P(o.getDouble("x").toFloat(), o.getDouble("y").toFloat())

        private fun pointMap(o: JSONObject?): Map<String, P> {
            val m = LinkedHashMap<String, P>()
            o?.keys()?.forEach { k -> m[k] = point(o.getJSONObject(k)) }
            return m
        }

        fun parse(text: String): Config {
            val j = JSONObject(text)
            val joy = j.getJSONObject("joystick")

            val states = LinkedHashMap<String, List<Probe>>()
            j.optJSONObject("states")?.let { s ->
                s.keys().forEach { name ->
                    val arr = s.getJSONArray(name)
                    states[name] = (0 until arr.length()).map { i ->
                        val o = arr.getJSONObject(i)
                        Probe(
                            o.getDouble("x").toFloat(),
                            o.getDouble("y").toFloat(),
                            Color.parseColor(o.getString("color")) and 0xFFFFFF,
                            o.optInt("tol", 30),
                        )
                    }
                }
            }

            return Config(
                tickMs = j.optLong("tickMs", 60).coerceIn(16, 1000),
                joystick = point(joy),
                joyRadius = joy.optDouble("radius", 0.1).toFloat(),
                attackAngle = j.optDouble("attackAngle", 0.0).toFloat(),
                buttons = pointMap(j.optJSONObject("buttons")),
                states = states,
                menuTaps = pointMap(j.optJSONObject("menuTaps")),
                vision = VisionConfig.fromJson(j),
                minimap = j.optJSONObject("minimap")?.takeIf { it.optBoolean("enabled", true) }?.let {
                    MinimapConfig(
                        Roi(
                            it.getDouble("x0").toFloat(), it.getDouble("y0").toFloat(),
                            it.getDouble("x1").toFloat(), it.getDouble("y1").toFloat(),
                        )
                    )
                },
            )
        }
    }
}
