package com.knifeking.ultimateai

import kotlin.math.abs

enum class RotationDirection {
    CLOCKWISE,
    COUNTERCLOCKWISE,
    UNKNOWN
}

data class RotationState(
    val direction: RotationDirection,
    val angularVelocityDegreesPerSecond: Float,
    val speedIncreasing: Boolean
)

class RotationAnalyzer {

    private var previousAngle: Float? = null
    private var previousTimeMs: Long? = null
    private var previousVelocity = 0f

    fun update(angleDegrees: Float, timestampMs: Long): RotationState {
        val oldAngle = previousAngle
        val oldTime = previousTimeMs

        if (oldAngle == null || oldTime == null || timestampMs <= oldTime) {
            previousAngle = normalize(angleDegrees)
            previousTimeMs = timestampMs
            previousVelocity = 0f

            return RotationState(
                RotationDirection.UNKNOWN,
                0f,
                false
            )
        }

        val deltaTime = (timestampMs - oldTime) / 1000f
        val deltaAngle = shortestDelta(
            oldAngle,
            normalize(angleDegrees)
        )

        val velocity = deltaAngle / deltaTime
        val speedIncreasing =
            abs(velocity) > abs(previousVelocity) + 1f

        previousAngle = normalize(angleDegrees)
        previousTimeMs = timestampMs
        previousVelocity = velocity

        val direction = when {
            velocity > 1f ->
                RotationDirection.COUNTERCLOCKWISE

            velocity < -1f ->
                RotationDirection.CLOCKWISE

            else ->
                RotationDirection.UNKNOWN
        }

        return RotationState(
            direction,
            velocity,
            speedIncreasing
        )
    }

    fun reset() {
        previousAngle = null
        previousTimeMs = null
        previousVelocity = 0f
    }

    private fun normalize(angle: Float): Float {
        return ((angle % 360f) + 360f) % 360f
    }

    private fun shortestDelta(from: Float, to: Float): Float {
        var delta = to - from

        if (delta > 180f) delta -= 360f
        if (delta < -180f) delta += 360f

        return delta
    }
}
