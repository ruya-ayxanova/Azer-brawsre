package com.azer.browser

import android.content.Context

object AzerBrowserDownloadNotificationFactory75 {

    fun create(
        context: Context,
        config: AzerBrowserDownloadNotificationConfig75 =
            AzerBrowserDownloadNotificationConfig75()
    ): AzerBrowserDownloadNotificationNotifier75 {

        val appContext = context.applicationContext

        AzerBrowserDownloadNotificationChannel75(
            appContext,
            config
        ).create()

        val publisher =
            AzerBrowserDownloadNotificationPublisher75(
                appContext,
                config
            )

        val events =
            AzerBrowserDownloadNotificationEventBus75()

        return AzerBrowserDownloadNotificationNotifier75(
            publisher,
            config,
            events
        )
    }
}
