
package com.azer.browser

class AzerBrowserDownloadBackendRuntimeCoordinator91(
    private val monitor: AzerBrowserDownloadBackendRuntimeMonitor91,
    private val observer: AzerBrowserDownloadBackendRuntimeObserver91,
    private val healthMonitor: AzerBrowserDownloadBackendRuntimeHealthMonitor91
) {

    fun snapshot(
        id: String
    ): AzerBrowserDownloadBackendRuntimeSnapshot91? {
        return observer.refresh(id) ?: monitor.snapshot(id)
    }

    fun health(): AzerBrowserDownloadBackendRuntimeHealth91 {
        return healthMonitor.check()
    }
}
