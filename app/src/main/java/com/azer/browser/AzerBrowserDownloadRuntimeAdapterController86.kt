package com.azer.browser

class AzerBrowserDownloadRuntimeAdapterController86(
    private val adapter: AzerBrowserDownloadRuntimeEngineAdapter86,
    private val monitor: AzerBrowserDownloadRuntimeAdapterMonitor86,
    private val cleanup: AzerBrowserDownloadRuntimeCallbackCleanup86
) {

    fun start(
        request: AzerBrowserDownloadAdapterRequest85,
        callback: AzerBrowserDownloadAdapterCallback85
    ): Boolean {
        return adapter.start(request, callback)
    }

    fun cancel(id: String): Boolean {
        return adapter.cancel(id)
    }

    fun isRunning(id: String): Boolean {
        return adapter.isRunning(id)
    }

    fun status(): AzerBrowserDownloadRuntimeAdapterStatus86 {
        return monitor.status()
    }

    fun removeCallback(id: String): Boolean {
        return cleanup.remove(id)
    }

    fun clearCallbacks() {
        cleanup.clear()
    }
}
