package com.azer.browser

import android.app.NotificationManager
import android.content.Context

class AzerBrowserDownloadNotificationPublisher75(
    private val context: Context,
    private val config: AzerBrowserDownloadNotificationConfig75
) {

    private val manager = context.getSystemService(
        Context.NOTIFICATION_SERVICE
    ) as NotificationManager

    private val builder =
        AzerBrowserDownloadNotificationBuilder75(context, config)

    fun publish(
        item: AzerBrowserDownloadNotificationItem75
    ): Boolean {

        if (!config.enabled) return false

        if (!AzerBrowserDownloadNotificationPermission75
                .isGranted(context)
        ) {
            return false
        }

        return try {
            manager.notify(
                AzerBrowserDownloadNotificationId75
                    .fromDownloadId(item.downloadId),
                builder.build(item)
            )
            true
        } catch (_: SecurityException) {
            false
        } catch (_: RuntimeException) {
            false
        }
    }

    fun cancel(downloadId: Long) {
        manager.cancel(
            AzerBrowserDownloadNotificationId75
                .fromDownloadId(downloadId)
        )
    }
}
