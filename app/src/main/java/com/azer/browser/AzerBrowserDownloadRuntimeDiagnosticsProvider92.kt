package com.azer.browser

class AzerBrowserDownloadRuntimeDiagnosticsProvider92(
    private val integration: AzerBrowserDownloadRuntimeIntegration92
) {

    fun collect(): AzerBrowserDownloadRuntimeDiagnostics92 {
        val health = integration.healthChecker.check()
        val ids = integration.monitor.activeIds()

        return AzerBrowserDownloadRuntimeDiagnostics92(
            connected = health.connected,
            activeTasks = health.activeTasks,
            activeIds = ids,
            healthy = health.healthy
        )
    }
}
