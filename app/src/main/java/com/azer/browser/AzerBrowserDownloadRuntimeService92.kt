package com.azer.browser

class AzerBrowserDownloadRuntimeService92(
    private val integration: AzerBrowserDownloadRuntimeIntegration92
) {

    private val coordinator = AzerBrowserDownloadRuntimeCoordinator92(
        integration
    )

    private val diagnostics =
        AzerBrowserDownloadRuntimeDiagnosticsProvider92(integration)

    fun getBackend(): AzerBrowserDownloadBackendFacade90 {
        return integration.backend
    }

    fun isConnected(): Boolean {
        return coordinator.isConnected()
    }

    fun activeCount(): Int {
        return coordinator.activeCount()
    }

    fun inspect(
        id: String
    ): AzerBrowserDownloadRuntimeSnapshot92 {
        return coordinator.inspect(id)
    }

    fun cancel(id: String): Boolean {
        return coordinator.cancel(id)
    }

    fun diagnostics(): AzerBrowserDownloadRuntimeDiagnostics92 {
        return diagnostics.collect()
    }
}
