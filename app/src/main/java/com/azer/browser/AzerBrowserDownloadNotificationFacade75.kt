package com.azer.browser

import android.content.Context

class AzerBrowserDownloadNotificationFacade75(
    context: Context,
    private val monitor: AzerBrowserDownloadProgressMonitor74
) {

    private val controller =
        AzerBrowserDownloadNotificationController75(
            context.applicationContext
        )

    private var attached = false

    @Synchronized
    fun start() {
        if (attached) return

        controller.attach(monitor)
        attached = true
    }

    @Synchronized
    fun stop() {
        if (!attached) return

        controller.detach(monitor)
        attached = false
    }

    fun resetTracking() {
        controller.resetTracking()
    }

    fun close() {
        stop()
    }
}
