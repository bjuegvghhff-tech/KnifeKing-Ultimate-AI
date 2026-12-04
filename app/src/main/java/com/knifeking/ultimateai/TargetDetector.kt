
package com.knifeking.ultimateai

import android.graphics.Bitmap
import android.graphics.Color
import kotlin.math.sqrt

data class DetectedTarget(
    val centerX: Float,
    val centerY: Float,
    val radius: Float,
    val confidence: Float
)

data class GameAnalysis(
    val goldenTarget: DetectedTarget?,
    val woodenTarget: DetectedTarget?,
    val redObstacles: Int,
    val detectedGoldenPixels: Int,
    val detectedWoodPixels: Int
)

class TargetDetector {

    fun analyze(bitmap: Bitmap): GameAnalysis {
        var goldCount = 0
        var woodCount = 0
        var redCount = 0

        var goldX = 0.0
        var goldY = 0.0
        var woodX = 0.0
        var woodY = 0.0

        for (y in 0 until bitmap.height step 2) {
            for (x in 0 until bitmap.width step 2) {

                val pixel = bitmap.getPixel(x, y)
                val r = Color.red(pixel)
                val g = Color.green(pixel)
                val b = Color.blue(pixel)

                val isGold =
                    r > 170 &&
                    g > 100 &&
                    b < 130 &&
                    r > g * 1.15

                val isWood =
                    r in 75..190 &&
                    g in 35..140 &&
                    b < 105 &&
                    r > g * 1.15 &&
                    g > b * 1.1

                val isRed =
                    r > 150 &&
                    g < 100 &&
                    b < 110

                if (isGold) {
                    goldCount++
                    goldX += x
                    goldY += y
                }

                if (isWood) {
                    woodCount++
                    woodX += x
                    woodY += y
                }

                if (isRed) {
                    redCount++
                }
            }
        }

        val goldTarget = createTarget(
            goldCount, goldX, goldY
        )

        val woodTarget = createTarget(
            woodCount, woodX, woodY
        )

        return GameAnalysis(
            goldenTarget = goldTarget,
            woodenTarget = woodTarget,
            redObstacles = redCount,
            detectedGoldenPixels = goldCount,
            detectedWoodPixels = woodCount
        )
    }

    private fun createTarget(
        count: Int,
        sumX: Double,
        sumY: Double
    ): DetectedTarget? {

        if (count < 30) return null

        return DetectedTarget(
            centerX = (sumX / count).toFloat(),
            centerY = (sumY / count).toFloat(),
            radius = sqrt(count.toFloat() / 3.14f) * 2f,
            confidence = (count / 500f).coerceIn(0f, 1f)
        )
    }
}
