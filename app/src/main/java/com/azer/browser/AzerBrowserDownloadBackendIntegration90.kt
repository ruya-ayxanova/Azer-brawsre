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
                return backend.start(request, callback)
                    is AzerBrowserDownloadBackendResult90.Accepted
            }

            override fun cancel(id: String): Boolean {
                return backend.cancel(id)
            }

            override fun isRunning(id: String): Boolean {
                return backend.get(id)?.state ==
                    AzerBrowserDownloadEngineBindingState89.RUNNING ||
                    backend.get(id)?.state ==
                    AzerBrowserDownloadEngineBindingState89.STARTING
            }
        }
    }

    fun backend(): AzerBrowserDownloadBackendFacade90 {
        return backend
    }
}
