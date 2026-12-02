package com.knifeking.ultimateai

import android.graphics.Bitmap
import android.graphics.Color
import kotlin.math.abs
import kotlin.math.sqrt

data class DetectedTarget(
    val centerX: Float,
    val centerY: Float,
    val radius: Float,
    val confidence: Float
)

data class GameAnalysis(
    val goldenTarget: DetectedTarget?,
    val redObstacles: Int,
    val detectedGoldenPixels: Int
)

class TargetDetector {

    fun analyze(bitmap: Bitmap): GameAnalysis {
        val width = bitmap.width
        val height = bitmap.height

        var goldenPixels = 0
        var redPixels = 0

        var sumX = 0.0
        var sumY = 0.0

        for (y in 0 until height step 2) {
            for (x in 0 until width step 2) {

                val pixel = bitmap.getPixel(x, y)

                val red = Color.red(pixel)
                val green = Color.green(pixel)
                val blue = Color.blue(pixel)

                val isGold =
                    red > 180 &&
                    green > 110 &&
                    blue < 120 &&
                    red > green

                val isRed =
                    red > 150 &&
                    green < 100 &&
                    blue < 110

                if (isGold) {
                    goldenPixels++
                    sumX += x
                    sumY += y
                }

                if (isRed) {
                    redPixels++
                }
            }
        }

        val target = if (goldenPixels > 100) {
            DetectedTarget(
                centerX = (sumX / goldenPixels).toFloat(),
                centerY = (sumY / goldenPixels).toFloat(),
                radius = sqrt(goldenPixels.toFloat() / 3.14f) * 2f,
                confidence = 0.5f
            )
        } else {
            null
        }

        return GameAnalysis(
            goldenTarget = target,
            redObstacles = redPixels,
            detectedGoldenPixels = goldenPixels
        )
    }
}
