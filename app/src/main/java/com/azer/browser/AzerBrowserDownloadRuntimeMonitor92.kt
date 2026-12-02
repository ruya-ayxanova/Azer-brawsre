package com.azer.browser

class AzerBrowserDownloadRuntimeMonitor92(
    private val registry: AzerBrowserDownloadRuntimeRegistry92,
    private val delegate: AzerBrowserDownloadBackendRuntimePort91
) {

    fun isRunning(id: String): Boolean {
        if (!registry.contains(id)) return false
        return delegate.isRunning(id)
    }

    fun activeCount(): Int {
        return registry.activeCount()
    }

    fun snapshot(id: String): AzerBrowserDownloadRuntimeSnapshot92 {
        val active = isRunning(id)

        val state = when {
            active -> AzerBrowserDownloadRuntimeState92.RUNNING
            registry.contains(id) -> AzerBrowserDownloadRuntimeState92.STARTING
            else -> AzerBrowserDownloadRuntimeState92.IDLE
        }

        return AzerBrowserDownloadRuntimeSnapshot92(
            id = id,
            state = state,
            active = active
        )
    }

    fun activeIds(): List<String> {
        return registry.all()
    }
}
