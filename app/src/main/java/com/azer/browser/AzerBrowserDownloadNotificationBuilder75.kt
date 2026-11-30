package com.azer.browser

import android.app.Notification
import android.content.Context
import android.os.Build

class AzerBrowserDownloadNotificationBuilder75(
    private val context: Context,
    private val config: AzerBrowserDownloadNotificationConfig75
) {

    fun build(
        item: AzerBrowserDownloadNotificationItem75
    ): Notification {

        val title =
            AzerBrowserDownloadNotificationText75.title(item.type)

        val builder = if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder(context, config.channelId)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(context)
        }

        return builder
            .setSmallIcon(android.R.drawable.stat_sys_download_done)
            .setContentTitle(title)
            .setContentText(item.fileName)
            .setStyle(
                Notification.BigTextStyle()
                    .bigText(item.message)
            )
            .setAutoCancel(true)
            .setCategory(Notification.CATEGORY_STATUS)
            .build()
    }
}
