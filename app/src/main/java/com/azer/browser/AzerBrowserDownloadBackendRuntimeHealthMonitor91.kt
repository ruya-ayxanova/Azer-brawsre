
package com.azer.browser

class AzerBrowserDownloadBackendRuntimeHealthMonitor91(
    private val monitor: AzerBrowserDownloadBackendRuntimeMonitor91,
    private val config: AzerBrowserDownloadBackendConfig90
) {

    fun check(): AzerBrowserDownloadBackendRuntimeHealth91 {

        val active = monitor.activeCount()

        return AzerBrowserDownloadBackendRuntimeHealth91(
            connected = true,
            activeTasks = active,
            maximumTasks = config.maxActiveTasks
        )
    }
}
