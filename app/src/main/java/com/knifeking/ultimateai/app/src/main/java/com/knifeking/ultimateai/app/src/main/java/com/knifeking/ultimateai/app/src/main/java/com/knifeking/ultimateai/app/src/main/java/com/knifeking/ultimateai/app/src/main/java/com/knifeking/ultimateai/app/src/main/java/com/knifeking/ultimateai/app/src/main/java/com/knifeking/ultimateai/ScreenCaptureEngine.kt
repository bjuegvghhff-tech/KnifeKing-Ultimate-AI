package com.knifeking.ultimateai

import android.graphics.Bitmap

class ScreenCaptureEngine {

    private var isRunning = false

    private var onFrameCaptured: ((Bitmap) -> Unit)? = null

    fun start(onFrame: (Bitmap) -> Unit) {
        if (isRunning) return

        onFrameCaptured = onFrame
        isRunning = true
    }

    fun processFrame(bitmap: Bitmap) {
        if (!isRunning) return

        onFrameCaptured?.invoke(bitmap)
    }

    fun stop() {
        isRunning = false
        onFrameCaptured = null
    }

    fun isActive(): Boolean {
        return isRunning
    }
}
