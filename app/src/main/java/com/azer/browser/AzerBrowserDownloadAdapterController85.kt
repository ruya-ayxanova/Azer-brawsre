package com.azer.browser

class AzerBrowserDownloadAdapterController85(
    private val starter: AzerBrowserDownloadAdapterStarter85,
    private val cancelHandler: AzerBrowserDownloadAdapterCancel85,
    private val registry: AzerBrowserDownloadAdapterRegistry85
) {

    fun start(
        request: AzerBrowserDownloadAdapterRequest85
    ): Boolean {
        return starter.start(request)
    }

    fun cancel(id: String): Boolean {
        return cancelHandler.cancel(id)
    }

    fun get(id: String): AzerBrowserDownloadAdapterTask85? {
        return registry.get(id)
    }

    fun getRunning(): List<AzerBrowserDownloadAdapterTask85> {
        return registry.running()
    }

    fun getAll(): List<AzerBrowserDownloadAdapterTask85> {
        return registry.all()
    }

    fun isRunning(id: String): Boolean {
        return registry.get(id)?.state ==
            AzerBrowserDownloadAdapterState85.RUNNING
    }
}
