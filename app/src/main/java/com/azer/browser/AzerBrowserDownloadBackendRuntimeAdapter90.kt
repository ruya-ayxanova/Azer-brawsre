package com.azer.browser

class AzerBrowserDownloadBackendRuntimeAdapter90(
    private val runtime: AzerBrowserDownloadBackendRuntimePort90
) {

    fun start(
        request: AzerBrowserDownloadEngineBindingRequest89,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): Boolean {
        return runtime.start(request, callback)
    }

    fun cancel(id: String): Boolean {
        return runtime.cancel(id)
    }

    fun isRunning(id: String): Boolean {
        return runtime.isRunning(id)
    }
}
