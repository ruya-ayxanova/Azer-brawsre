package com.azer.browser

class AzerBrowserDownloadMonitorLifecycle74(
    private val monitor: AzerBrowserDownloadProgressMonitor74
) {

    fun onScreenVisible() {
        monitor.start()
    }

    fun onScreenHidden() {
        monitor.stop()
    }

    fun onManualRefresh() {
        monitor.refreshNow()
    }

    fun close() {
        monitor.close()
    }
}
