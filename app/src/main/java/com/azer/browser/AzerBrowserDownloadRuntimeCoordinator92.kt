package com.azer.browser

class AzerBrowserDownloadRuntimeCoordinator92(
    private val integration: AzerBrowserDownloadRuntimeIntegration92
) {

    fun isConnected(): Boolean {
        return integration.healthChecker.check().healthy
    }

    fun activeCount(): Int {
        return integration.monitor.activeCount()
    }

    fun inspect(id: String): AzerBrowserDownloadRuntimeSnapshot92 {
        return integration.monitor.snapshot(id)
    }

    fun cancel(id: String): Boolean {
        return AzerBrowserDownloadRuntimeCancelHandler92(
            integration.runtimePort
        ).cancel(id)
    }
}
