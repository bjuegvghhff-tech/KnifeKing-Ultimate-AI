package com.knifeking.ultimateai

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build

class ScreenCaptureService : Service() {

    override fun onCreate() {
        super.onCreate()
        criarNotificacao()
    }

    private fun criarNotificacao() {
        val channelId = "knife_king_capture"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Captura de tela",
                NotificationManager.IMPORTANCE_LOW
            )
            getSystemService(NotificationManager::class.java)
                .createNotificationChannel(channel)
        }

        val notification = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(this, channelId)
                .setContentTitle("KnifeKing Ultimate AI")
                .setContentText("Serviço preparado")
                .setSmallIcon(android.R.drawable.ic_menu_view)
                .build()
        } else {
            Notification.Builder(this)
                .setContentTitle("KnifeKing Ultimate AI")
                .setContentText("Serviço preparado")
                .setSmallIcon(android.R.drawable.ic_menu_view)
                .build()
        }

        startForeground(1, notification)
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
