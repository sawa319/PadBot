package com.padbot.vision

import org.json.JSONObject
import java.io.File
import javax.imageio.ImageIO
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/**
 * Kiểm thử hồi quy trên ảnh chụp thật của game (960x540, đúng khung PadBot nhận được),
 * dùng đúng khối "vision" trong assets/layout.json.
 * Khung này có 7 cầu thủ đỏ (đội nhà), 1 mũi tên đánh dấu và ~8 cầu thủ áo trắng.
 */
class RealFrameTest {
    private fun source(): PixelSource {
        val img = ImageIO.read(javaClass.getResourceAsStream("/match_defending.png"))
        val w = img.width
        val h = img.height
        val px = IntArray(w * h)
        img.getRGB(0, 0, w, h, px, 0, w)
        return IntArraySource(px, w, h)
    }

    private fun config(): VisionConfig {
        val text = File("src/main/assets/layout.json").readText()
        return VisionConfig.fromJson(JSONObject(text))
    }

    @Test fun layoutVisionBlockIsEnabledAndParsed() {
        val c = config()
        assertTrue(c.enabled)
        assertTrue(!c.useBall)
        assertEquals(7, c.exclude.size)
        assertNotNull(c.marker)
    }

    @Test fun detectsHomePlayersMarkerAndMostOpponents() {
        val d = Detector(config()).detect(source())
        assertEquals(0, d.ball.size)                      // useBall=false
        assertEquals(1, d.marker.size)                    // mũi tên trên cầu thủ đang điều khiển
        assertTrue(d.self.size in 6..8, "self=${d.self.size}")
        assertTrue(d.opponents.size in 5..9, "opp=${d.opponents.size}")
    }

    @Test fun controlledPlayerIsTheOneUnderTheMarker() {
        val d = Detector(config()).detect(source())
        val me = pickControlled(d, null)
        assertNotNull(me)
        // Cầu thủ đỏ dưới mũi tên nằm quanh (656, 174) trên khung 960x540.
        assertTrue(kotlin.math.abs(me.x - 656f / 960f) < 0.03f && kotlin.math.abs(me.y - 174f / 540f) < 0.03f)
    }

    @Test fun overlayBlocksDoNotProduceDetections() {
        val d = Detector(config()).detect(source())
        // Không có blob nào nằm trong minimap hoặc thanh tên cầu thủ.
        val bad = (d.self + d.opponents + d.marker).filter {
            (it.x in 0.44f..0.56f && it.y in 0.66f..0.94f) || (it.x in 0.42f..0.58f && it.y > 0.93f)
        }
        assertEquals(0, bad.size)
    }
}
