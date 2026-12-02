package com.azer.browser

class AzerBrowserDownloadBootstrapLifecycle93(
    private val bootstrap: AzerBrowserDownloadBootstrap93
) {

    fun isReady(): Boolean {
        return bootstrap.monitor.snapshot().state ==
            AzerBrowserDownloadBootstrapState93.READY
    }

    fun currentState(): AzerBrowserDownloadBootstrapState93 {
        return bootstrap.monitor.snapshot().state
    }

    fun activeTasks(): Int {
        return bootstrap.integration.monitor.activeCount()
    }

    fun diagnostics(): AzerBrowserDownloadBootstrapDiagnostics93 {
        return AzerBrowserDownloadDiagnosticsProvider93(
            monitor = bootstrap.monitor,
            integration = bootstrap.integration
        ).collect()
    }
}
