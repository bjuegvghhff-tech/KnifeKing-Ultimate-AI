package com.knifeking.ultimateai

import android.graphics.Bitmap
import android.graphics.Color

data class WoodTarget(
    val centerX: Float,
    val centerY: Float,
    val detectedPixels: Int,
    val confidence: Float
)

class WoodTargetDetector {

    fun detect(bitmap: Bitmap): WoodTarget? {
        var pixelCount = 0
        var sumX = 0.0
        var sumY = 0.0

        for (y in 0 until bitmap.height step 2) {
            for (x in 0 until bitmap.width step 2) {

                val pixel = bitmap.getPixel(x, y)

                val red = Color.red(pixel)
                val green = Color.green(pixel)
                val blue = Color.blue(pixel)

                val isWoodColor =
                    red in 90..210 &&
                    green in 45..155 &&
                    blue in 15..100 &&
                    red > green &&
                    green > blue

                if (isWoodColor) {
                    pixelCount++
                    sumX += x
                    sumY += y
                }
            }
        }

        if (pixelCount < 80) {
            return null
        }

        return WoodTarget(
            centerX = (sumX / pixelCount).toFloat(),
            centerY = (sumY / pixelCount).toFloat(),
            detectedPixels = pixelCount,
            confidence = 0.5f
        )
    }
}
