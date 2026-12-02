package com.azer.browser

class AzerBrowserDownloadDiagnosticsProvider93(
    private val monitor: AzerBrowserDownloadBootstrapMonitor93,
    private val integration: AzerBrowserDownloadRuntimeIntegration92
) {

    fun collect(): AzerBrowserDownloadBootstrapDiagnostics93 {
        val snapshot = monitor.snapshot()
        val health = integration.healthChecker.check()

        return AzerBrowserDownloadBootstrapDiagnostics93(
            state = snapshot.state,
            activeTasks = snapshot.activeTasks,
            registeredCallbacks = snapshot.registeredCallbacks,
            runtimeConnected = health.connected
        )
    }
}
