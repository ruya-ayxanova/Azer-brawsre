package com.azer.browser

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

class AzerBrowserDownloadNotificationChannel75(
    private val context: Context,
    private val config: AzerBrowserDownloadNotificationConfig75
) {

    fun create() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

        val manager = context.getSystemService(
            Context.NOTIFICATION_SERVICE
        ) as NotificationManager

        val channel = NotificationChannel(
            config.channelId,
            config.channelName,
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Azer Browser dosya indirme bildirimleri"
            enableVibration(true)
        }

        manager.createNotificationChannel(channel)
    }
}
