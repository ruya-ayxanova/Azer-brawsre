package com.azer.browser

class AzerBrowserDownloadRuntimeHealthChecker92(
    private val registry: AzerBrowserDownloadRuntimeRegistry92,
    private val delegate: AzerBrowserDownloadBackendRuntimePort91
) {

    fun check(): AzerBrowserDownloadRuntimeHealth92 {
        val activeIds = registry.all()

        val connected = try {
            activeIds.all { delegate.isRunning(it) || registry.contains(it) }
        } catch (_: Exception) {
            false
        }

        return AzerBrowserDownloadRuntimeHealth92(
            connected = connected,
            activeTasks = registry.activeCount(),
            registryAvailable = true
        )
    }
}
