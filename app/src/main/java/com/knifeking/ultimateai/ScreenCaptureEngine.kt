package com.knifeking.ultimateai

import android.graphics.Bitmap

class ScreenCaptureEngine(
    private val onFrameCaptured: (Bitmap) -> Unit
) {
    fun processFrame(bitmap: Bitmap) {
        onFrameCaptured(bitmap)
    }
}
