package com.padbot.vision

import kotlin.math.atan2
import kotlin.math.hypot
import kotlin.math.PI

/**
 * Mọi khoảng cách dùng đơn vị "chiều cao màn hình": x được nhân `aspect` (= width/height)
 * để khoảng cách theo x và y có cùng thước đo. Ngưỡng trong VisionConfig theo đơn vị này.
 */
fun dist(ax: Float, ay: Float, bx: Float, by: Float, aspect: Float): Float =
    hypot((ax - bx) * aspect, ay - by)

/** Góc màn hình theo độ: 0 = sang phải, 90 = xuống dưới (trục y hướng xuống). */
fun angleDeg(fromX: Float, fromY: Float, toX: Float, toY: Float, aspect: Float): Float =
    angleOf((toX - fromX) * aspect, toY - fromY)

fun angleOf(vx: Float, vy: Float): Float {
    var a = (atan2(vy, vx) * 180.0 / PI).toFloat()
    if (a < 0f) a += 360f
    return a
}
