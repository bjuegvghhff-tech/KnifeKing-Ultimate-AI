package com.knifeking.ultimateai

import kotlin.math.abs

data class LaunchDecision(
    val shouldLaunch: Boolean,
    val recommendedDelayMs: Long,
    val confidence: Float,
    val reason: String
)

class LaunchPredictor {

    fun predict(
        targetAngle: Float,
        knifeAngle: Float,
        angularVelocity: Float,
        targetRadius: Float
    ): LaunchDecision {

        if (abs(angularVelocity) < 1f) {
            return LaunchDecision(
                false,
                0L,
                0f,
                "Rotação muito lenta ou não detectada"
            )
        }

        if (targetRadius <= 0f) {
            return LaunchDecision(
                false,
                0L,
                0f,
                "Tamanho do alvo inválido"
            )
        }

        val difference = normalize(targetAngle - knifeAngle)

        val direction = if (angularVelocity > 0f) {
            1f
        } else {
            -1f
        }

        val angleToTarget = if (direction > 0f) {
            difference
        } else {
            -normalize(knifeAngle - targetAngle)
        }

        val timeSeconds = abs(angleToTarget / angularVelocity)

        val delay = (timeSeconds * 1000f).toLong()

        val confidence = (
            1f - abs(angleToTarget) / 360f
        ).coerceIn(0f, 1f)

        return LaunchDecision(
            shouldLaunch = delay <= 250L,
            recommendedDelayMs = delay,
            confidence = confidence,
            reason = "Tempo estimado até o alinhamento"
        )
    }

    private fun normalize(angle: Float): Float {
        return ((angle % 360f) + 360f) % 360f
    }
}
