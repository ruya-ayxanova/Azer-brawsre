package com.azer.browser

class AzerBrowserDownloadRuntimeCancelService93(
    private val integration: AzerBrowserDownloadRuntimeIntegration92
) {

    fun cancel(id: String): Boolean {
        if (id.isBlank()) return false

        return integration.runtimePort.cancel(id)
    }

    fun isRunning(id: String): Boolean {
        if (id.isBlank()) return false

        return integration.runtimePort.isRunning(id)
    }

    fun activeCount(): Int {
        return integration.registry.activeCount()
    }
}
