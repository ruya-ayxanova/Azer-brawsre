package com.azer.browser

class AzerBrowserDownloadBackendEngine90(
    private val runtime: AzerBrowserDownloadBackendRuntimeAdapter90
) : AzerBrowserDownloadEngineBackend89 {

    override fun start(
        request: AzerBrowserDownloadEngineBindingRequest89,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): Boolean {
        return runtime.start(request, callback)
    }

    override fun cancel(id: String): Boolean {
        return runtime.cancel(id)
    }

    override fun isRunning(id: String): Boolean {
        return runtime.isRunning(id)
    }
}
