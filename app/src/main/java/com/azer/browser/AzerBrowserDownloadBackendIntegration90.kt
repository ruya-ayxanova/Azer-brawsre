package com.azer.browser

class AzerBrowserDownloadBackendIntegration90(
    private val backend: AzerBrowserDownloadBackendFacade90
) {

    fun createEngine(): AzerBrowserDownloadEngineBackend89 {
        return object : AzerBrowserDownloadEngineBackend89 {

            override fun start(
                request: AzerBrowserDownloadEngineBindingRequest89,
                callback: AzerBrowserDownloadEngineBindingCallback89
            ): Boolean {
                val result = backend.start(request, callback)
                return result is AzerBrowserDownloadBackendResult90.Accepted
            }

            override fun cancel(id: String): Boolean {
                return backend.cancel(id)
            }

            override fun isRunning(id: String): Boolean {
                val state = backend.get(id)?.state
                return state == AzerBrowserDownloadEngineBindingState89.RUNNING ||
                    state == AzerBrowserDownloadEngineBindingState89.STARTING
            }
        }
    }

    fun backend(): AzerBrowserDownloadBackendFacade90 {
        return backend
    }
}
