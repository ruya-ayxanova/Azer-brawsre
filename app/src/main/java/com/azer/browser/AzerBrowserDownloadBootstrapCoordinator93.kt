package com.azer.browser

class AzerBrowserDownloadBootstrapCoordinator93(
    private val bootstrap: AzerBrowserDownloadBootstrap93
) {

    private val lifecycle =
        AzerBrowserDownloadBootstrapLifecycle93(bootstrap)

    private val cancelService =
        AzerBrowserDownloadRuntimeCancelService93(
            bootstrap.integration
        )

    fun isReady(): Boolean {
        return lifecycle.isReady()
    }

    fun state(): AzerBrowserDownloadBootstrapState93 {
        return lifecycle.currentState()
    }

    fun cancel(id: String): Boolean {
        return cancelService.cancel(id)
    }

    fun isRunning(id: String): Boolean {
        return cancelService.isRunning(id)
    }

    fun activeCount(): Int {
        return lifecycle.activeTasks()
    }

    fun diagnostics(): AzerBrowserDownloadBootstrapDiagnostics93 {
        return lifecycle.diagnostics()
    }
}
