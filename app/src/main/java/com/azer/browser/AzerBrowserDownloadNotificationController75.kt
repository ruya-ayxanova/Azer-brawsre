package com.azer.browser

import android.content.Context

class AzerBrowserDownloadNotificationController75(
    context: Context,
    config: AzerBrowserDownloadNotificationConfig75 =
        AzerBrowserDownloadNotificationConfig75()
) {

    private val notifier =
        AzerBrowserDownloadNotificationFactory75.create(
            context,
            config
        )

    private val monitorBridge =
        AzerBrowserDownloadNotificationMonitorBridge75(notifier)

    fun attach(
        monitor: AzerBrowserDownloadProgressMonitor74
    ) {
        monitor.register(monitorBridge)
    }

    fun detach(
        monitor: AzerBrowserDownloadProgressMonitor74
    ) {
        monitor.unregister(monitorBridge)
    }

    fun resetTracking() {
        monitorBridge.reset()
    }
}
