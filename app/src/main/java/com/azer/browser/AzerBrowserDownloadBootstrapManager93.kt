package com.azer.browser

class AzerBrowserDownloadBootstrapManager93(
    private val bootstrap: AzerBrowserDownloadBootstrap93
) {

    private val coordinator =
        AzerBrowserDownloadBootstrapCoordinator93(bootstrap)

    fun getBackend(): AzerBrowserDownloadBackendFacade90 {
        return bootstrap.integration.backend
    }

    fun isReady(): Boolean {
        return coordinator.isReady()
    }

    fun getState(): AzerBrowserDownloadBootstrapState93 {
        return coordinator.state()
    }

    fun cancel(id: String): Boolean {
        return coordinator.cancel(id)
    }

    fun isRunning(id: String): Boolean {
        return coordinator.isRunning(id)
    }

    fun activeCount(): Int {
        return coordinator.activeCount()
    }

    fun diagnostics(): AzerBrowserDownloadBootstrapDiagnostics93 {
        return coordinator.diagnostics()
    }
}
