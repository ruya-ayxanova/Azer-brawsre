package com.azer.browser

class AzerBrowserDownloadRuntimeEngineAdapter86(
    private val starter: AzerBrowserDownloadRuntimeStarter86,
    private val runtime: AzerBrowserDownloadRuntimeFacade81
) : AzerBrowserDownloadAdapterEngine85 {

    override fun start(
        request: AzerBrowserDownloadAdapterRequest85,
        callback: AzerBrowserDownloadAdapterCallback85
    ): Boolean {
        return starter.start(request, callback).started
    }

    override fun cancel(id: String): Boolean {
        return runtime.cancel(id)
    }

    override fun isRunning(id: String): Boolean {
        return runtime.getRunning().any { it.id == id }
    }
}
