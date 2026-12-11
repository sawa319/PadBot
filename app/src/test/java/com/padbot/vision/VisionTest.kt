package com.padbot.vision

import org.json.JSONObject
import kotlin.math.abs
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** Khung giả lập NỬA độ phân giải (640x360) giống ảnh PadBot thực sự chụp. */
class VisionTest {
    private val w = 640
    private val h = 360

    private fun frame(): IntArray = IntArray(w * h) { 0xFF288C32.toInt() } // sân cỏ

    private fun disc(px: IntArray, cx: Int, cy: Int, r: Int, rgb: Int) {
        for (y in (cy - r)..(cy + r)) for (x in (cx - r)..(cx + r)) {
            if (x in 0 until w && y in 0 until h && (x - cx) * (x - cx) + (y - cy) * (y - cy) <= r * r)
                px[y * w + x] = 0xFF000000.toInt() or rgb
        }
    }

    private fun scene(ballX: Int = 400, ballY: Int = 150): IntArray {
        val px = frame()
        disc(px, ballX, ballY, 4, 0xFFFFFF)
        for ((x, y) in listOf(350 to 160, 250 to 200, 450 to 100)) disc(px, x, y, 7, 0x1E3CDC)
        for ((x, y) in listOf(380 to 165, 500 to 175)) disc(px, x, y, 7, 0xD22828)
        disc(px, 50, 30, 4, 0xFFFFFF) // vật thể trắng trên HUD, nằm ngoài ROI
        return px
    }

    @Test fun detectsBallPlayersAndIgnoresHud() {
        val d = Detector(VisionConfig()).detect(IntArraySource(scene(), w, h))
        assertEquals(1, d.ball.size)
        assertTrue(abs(d.ball[0].x - 400f / w) < 0.01f && abs(d.ball[0].y - 150f / h) < 0.01f)
        assertEquals(3, d.self.size)
        assertEquals(2, d.opponents.size)
    }

    @Test fun trackerFollowsAndCoastsWhenLost() {
        val cfg = VisionConfig()
        val det = Detector(cfg)
        val tr = BallTracker(cfg)
        val a = w.toFloat() / h
        assertNotNull(tr.update(det.detect(IntArraySource(scene(400, 150), w, h)).ball, a, 0.06f))
        val moved = tr.update(det.detect(IntArraySource(scene(406, 150), w, h)).ball, a, 0.06f)
        assertNotNull(moved)
        assertTrue(moved.visible)
        val coast = tr.update(emptyList(), a, 0.06f)
        assertNotNull(coast)
        assertFalse(coast.visible)
        repeat(cfg.maxLostFrames + 1) { tr.update(emptyList(), a, 0.06f) }
        assertNull(tr.update(emptyList(), a, 0.06f))
    }

    @Test fun attackerChasesBallThenShootsNearGoal() {
        val cfg = VisionConfig()
        // Bóng bên phải cầu thủ gần nhất -> chạy về phía bóng (góc gần 0°/360° theo trục màn hình).
        val chase = VisionPipeline(cfg).process(scene(), w, h, 0L, Phase.ATTACKING)
        val ang = chase.angleDeg!!
        assertTrue(ang < 40f || ang > 320f, "angle=$ang")

        // Có bóng sát cầu thủ, đứng gần khung thành bên phải -> sút.
        val px = frame()
        disc(px, 550, 180, 4, 0xFFFFFF)
        disc(px, 538, 183, 7, 0x1E3CDC)
        val shoot = VisionPipeline(cfg).process(px, w, h, 0L, Phase.ATTACKING)
        assertEquals(Action.SHOOT, shoot.action)
    }

    @Test fun defenderTacklesWhenClose() {
        val px = frame()
        disc(px, 300, 180, 4, 0xFFFFFF)
        disc(px, 287, 182, 7, 0x1E3CDC)
        val dec = VisionPipeline(VisionConfig()).process(px, w, h, 0L, Phase.DEFENDING)
        assertEquals(Action.TACKLE, dec.action)
    }

    @Test fun opponentsByShapeIgnoreLinesAndRedPlayers() {
        val px = frame()
        for (x in 0 until w) for (y in 300..301) px[y * w + x] = 0xFFEEEEEE.toInt() // vạch sân
        disc(px, 200, 200, 7, 0xD22323)
        disc(px, 300, 200, 7, 0xEEEEEE)
        disc(px, 400, 200, 7, 0x202080)
        val cfg = VisionConfig(self = ColorSpec(0xD22323, 48, 6, 200), opponentByShape = true)
        val d = Detector(cfg).detect(IntArraySource(px, w, h))
        assertEquals(1, d.self.size)
        assertEquals(2, d.opponents.size)
    }

    @Test fun minimapSeesHolderAndPasses() {
        val px = frame()
        fun box(x: Int, y: Int, size: Int, rgb: Int) {
            for (j in y until y + size) for (i in x until x + size) px[j * w + i] = rgb
        }
        box(318, 178, 9, 0x1A1008) // viền đen của cầu thủ đang điều khiển
        box(319, 179, 7, 0xD01010)
        box(321, 181, 3, 0xE8A0A0) // bóng đè lên icon
        box(320, 168, 6, 0x5C90E8) // đối thủ chắn phía trước
        val mm = Minimap(MinimapConfig(Roi(0.25f, 0.1f, 0.75f, 0.9f)))
        val r = mm.process(IntArraySource(px, w, h), 0L, false)!!
        assertEquals(Phase.ATTACKING, r.phase)
        assertEquals(Action.PASS, r.decision.action)
    }

    @Test fun configParsingAndGoalMirroring() {
        val none = VisionConfig.fromJson(JSONObject("""{"tickMs":60}"""))
        assertFalse(none.enabled) // không có khối vision => giữ hành vi cũ

        val on = VisionConfig.fromJson(JSONObject("""
            {"vision":{"enabled":true,"step":2,"ball":{"color":"#FFFFFF","tol":30,"minArea":2,"maxArea":20},
                       "goal":{"x":0.95,"y":0.4}}}
        """))
        assertTrue(on.enabled)
        assertEquals(0xFFFFFF, on.ball.rgb)
        assertEquals(30, on.ball.tol)
        assertEquals(0.4f, on.goalY)
        assertEquals(0.95f, on.forAttackAngle(0f).goalX)
        assertTrue(abs(on.forAttackAngle(180f).goalX - 0.05f) < 1e-5f)
    }
}
