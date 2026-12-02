package com.azer.browser

class AzerBrowserDownloadBootstrapMonitor93(
    private val integration: AzerBrowserDownloadRuntimeIntegration92,
    private val callbacks: AzerBrowserDownloadCallbackRegistry93
) {

    fun snapshot(): AzerBrowserDownloadBootstrapSnapshot93 {
        val health = integration.healthChecker.check()

        val state = if (health.healthy) {
            AzerBrowserDownloadBootstrapState93.READY
        } else {
            AzerBrowserDownloadBootstrapState93.ERROR
        }

        return AzerBrowserDownloadBootstrapSnapshot93(
            state = state,
            activeTasks = integration.monitor.activeCount(),
            registeredCallbacks = callbacks.size(),
            message = if (health.healthy) {
                "Download runtime is available"
            } else {
                "Download runtime health check failed"
            }
        )
    }
}
