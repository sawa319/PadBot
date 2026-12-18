package com.padbot.vision

import org.json.JSONObject
import java.io.File
import javax.imageio.ImageIO
import kotlin.math.abs
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class MinimapTest {
    private val w = 960
    private val h = 540

    private fun config(): VisionConfig =
        VisionConfig.fromJson(JSONObject(File("src/main/assets/layout.json").readText()))

    // ---- khung giả lập: sân minimap + các biểu tượng 5x5 ----
    private fun frame(): IntArray = IntArray(w * h) { 0xFF55732D.toInt() }
    private fun rect(px: IntArray, cx: Int, cy: Int, half: Int, rgb: Int) {
        for (y in cy - half..cy + half) for (x in cx - half..cx + half) px[y * w + x] = 0xFF000000.toInt() or rgb
    }
    private fun ours(px: IntArray, x: Int, y: Int) = rect(px, x, y, 2, 0xD00A10)
    private fun opp(px: IntArray, x: Int, y: Int) = rect(px, x, y, 2, 0xA8ACB6)
    private fun me(px: IntArray, x: Int, y: Int) { rect(px, x, y, 3, 0x101010); rect(px, x, y, 2, 0xD00A10) }
    private fun ball(px: IntArray, x: Int, y: Int) = rect(px, x, y, 1, 0xF0F0F2)
    private fun read(px: IntArray) = MinimapReader(config().minimap).read(IntArraySource(px, w, h))

    @Test fun readsPositionsInMetres() {
        val px = frame()
        me(px, 480, 430)
        ours(px, 460, 470); opp(px, 500, 400); ball(px, 486, 430)
        val p = read(px)
        val me = p.me
        assertNotNull(me)
        assertTrue(abs(me.x - 34.4f) < 1.5f && abs(me.y - 52.5f) < 1.5f, "me=$me")
        assertEquals(1, p.opponents.size)
        assertNotNull(p.ball)
    }

    @Test fun overlappingOpponentsAreSplit() {
        val px = frame()
        me(px, 480, 470)
        opp(px, 470, 420); opp(px, 473, 420)    // hai biểu tượng chồng nhau
        val p = read(px)
        assertEquals(2, p.opponents.size)
    }

    @Test fun ownerAndPhaseFollowNearestPlayerToBall() {
        val cfg = config().minimap
        val s = PitchSteering(cfg)

        val a = frame(); me(a, 480, 430); ball(a, 486, 430); opp(a, 520, 380)
        assertEquals(Phase.ATTACKING, s.phaseOf(read(a)))

        val b = frame(); me(b, 480, 470); opp(b, 500, 430); ball(b, 505, 430)
        assertEquals(Phase.DEFENDING, s.phaseOf(read(b)))
    }

    @Test fun attackerRunsUpfieldThenShootsNearGoal() {
        val s = PitchSteering(config().minimap)

        val far = frame(); me(far, 480, 450); ball(far, 486, 450)
        val d1 = s.decide(read(far), Phase.ATTACKING)
        val ang = d1.angleDeg!!
        assertTrue(ang in 240f..300f, "angle=$ang")     // quy ước màn hình: 270° = lên
        assertEquals(Action.SPRINT, d1.action)

        val near = frame(); me(near, 480, 372); ball(near, 486, 372)
        assertEquals(Action.SHOOT, s.decide(read(near), Phase.ATTACKING).action)
    }

    @Test fun defenderPressesBallAndTacklesWhenClose() {
        val s = PitchSteering(config().minimap)
        val far = frame(); me(far, 480, 480); opp(far, 480, 430); ball(far, 484, 430)
        assertEquals(Action.SPRINT, s.decide(read(far), Phase.DEFENDING).action)

        val close = frame(); me(close, 480, 436); ball(close, 483, 436); opp(close, 500, 420)
        assertEquals(Action.TACKLE, s.decide(read(close), Phase.DEFENDING).action)
    }

    // ---- ảnh chụp thật ----
    @Test fun realFrame() {
        val img = ImageIO.read(javaClass.getResourceAsStream("/match_defending.png"))
        val px = IntArray(img.width * img.height)
        img.getRGB(0, 0, img.width, img.height, px, 0, img.width)
        val src = IntArraySource(px, img.width, img.height)
        val cfg = config().minimap
        val p = MinimapReader(cfg).read(src)

        assertTrue(p.ours.size in 9..11, "ours=${p.ours.size}")
        assertTrue(p.opponents.size in 9..11, "opp=${p.opponents.size}")
        assertNotNull(p.ball)
        val me = p.me
        assertNotNull(me)
        assertTrue(abs(me.x - 50f) < 3f && abs(me.y - 52f) < 3f, "me=$me")

        // Quả bóng nằm sát một cầu thủ đối thủ, khớp nhãn nút PRESSURE trong ảnh => đang phòng thủ.
        assertEquals(Owner.THEIRS, p.owner(cfg.looseM))
        assertEquals(Phase.DEFENDING, PitchSteering(cfg).phaseOf(p))
    }
}
