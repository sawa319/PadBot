package com.padbot.vision

/**
 * Gắn Detector -> BallTracker -> Steering. Gọi `process` mỗi tick với khung vừa chụp.
 * `lastDetections` / `lastBall` / `lastMe` dùng cho debug và để Brain biết đã "thấy" bóng chưa.
 */
class VisionPipeline(cfg: VisionConfig) {
    private val detector = Detector(cfg)
    private val tracker = BallTracker(cfg)
    private val steering = Steering(cfg)
    private var lastMs = -1L

    var lastDetections: Detections? = null; private set
    var lastBall: BallState? = null; private set
    var lastMe: Blob? = null; private set

    fun process(src: PixelSource, nowMs: Long, phase: Phase): Decision {
        val dt = if (lastMs < 0) 0.06f else (nowMs - lastMs) / 1000f
        lastMs = nowMs
        val det = detector.detect(src)
        val ball = tracker.update(det.ball, det.aspect, dt)
        val me = pickControlled(det, ball)
        lastDetections = det; lastBall = ball; lastMe = me
        return steering.decide(phase, det, ball, me)
    }

    fun process(pixels: IntArray, width: Int, height: Int, nowMs: Long, phase: Phase): Decision =
        process(IntArraySource(pixels, width, height), nowMs, phase)

    fun reset() { tracker.reset(); lastMs = -1L }
}
