package com.azer.browser

class AzerBrowserDownloadBootstrapService93(
    backendConfig: AzerBrowserDownloadBackendConfig90,
    runtime: AzerBrowserDownloadRuntimeFacade81,
    eventBus: AzerBrowserUnifiedDownloadEventBus80
) {

    private val bootstrap =
        AzerBrowserDownloadBootstrapFactory93().create(
            backendConfig = backendConfig,
            runtime = runtime,
            eventBus = eventBus
        )

    private val manager =
        AzerBrowserDownloadBootstrapManager93(bootstrap)

    fun backend(): AzerBrowserDownloadBackendFacade90 {
        return manager.getBackend()
    }

    fun isReady(): Boolean {
        return manager.isReady()
    }

    fun state(): AzerBrowserDownloadBootstrapState93 {
        return manager.getState()
    }

    fun cancel(id: String): Boolean {
        return manager.cancel(id)
    }

    fun isRunning(id: String): Boolean {
        return manager.isRunning(id)
    }

    fun activeCount(): Int {
        return manager.activeCount()
    }

    fun diagnostics(): AzerBrowserDownloadBootstrapDiagnostics93 {
        return manager.diagnostics()
    }
}
