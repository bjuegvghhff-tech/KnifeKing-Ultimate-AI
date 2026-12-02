package com.knifeking.ultimateai

import android.graphics.Bitmap
import android.graphics.Color
import kotlin.math.sqrt

data class DetectedKnife(
    val centerX: Float,
    val centerY: Float,
    val length: Float,
    val confidence: Float
)

data class KnifeAnalysis(
    val knives: List<DetectedKnife>,
    val totalDetected: Int
)

class KnifeDetector {

    fun analyze(bitmap: Bitmap): KnifeAnalysis {
        val detected = mutableListOf<DetectedKnife>()

        val width = bitmap.width
        val height = bitmap.height

        // Procura regiões claras que podem representar facas.
        // É um detector experimental baseado em cores.
        val step = 3

        for (y in 0 until height step step) {
            for (x in 0 until width step step) {
                val pixel = bitmap.getPixel(x, y)

                val red = Color.red(pixel)
                val green = Color.green(pixel)
                val blue = Color.blue(pixel)

                val isLightMetal =
                    red > 190 &&
                    green > 190 &&
                    blue > 185

                if (isLightMetal) {
                    detected.add(
                        DetectedKnife(
                            centerX = x.toFloat(),
                            centerY = y.toFloat(),
                            length = sqrt(
                                (red + green + blue).toFloat()
                            ),
                            confidence = 0.25f
                        )
                    )
                }
            }
        }

        return KnifeAnalysis(
            knives = detected.take(100),
            totalDetected = detected.size
        )
    }
}
