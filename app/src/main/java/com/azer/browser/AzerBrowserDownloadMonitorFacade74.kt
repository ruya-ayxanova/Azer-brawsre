package com.azer.browser

import android.content.Context

class AzerBrowserDownloadMonitorFacade74(
    context: Context,
    liveUi: AzerBrowserDownloadLiveFacade72
) {

    private val monitor =
        AzerBrowserDownloadMonitorFactory74.create(context)

    private val bridge =
        AzerBrowserDownloadMonitorUiBridge74(liveUi)

    private val lifecycle =
        AzerBrowserDownloadMonitorLifecycle74(monitor)

    init {
        monitor.register(bridge)
    }

    fun start() {
        lifecycle.onScreenVisible()
    }

    fun stop() {
        lifecycle.onScreenHidden()
    }

    fun refresh() {
        lifecycle.onManualRefresh()
    }

    fun state(): AzerBrowserDownloadMonitorState74 {
        return monitor.state()
    }

    fun close() {
        monitor.unregister(bridge)
        lifecycle.close()
    }
}
