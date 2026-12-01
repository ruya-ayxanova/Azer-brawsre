package com.azer.browser

class AzerBrowserDownloadIntegrationFacade84(
    private val controller: AzerBrowserDownloadIntegrationController84,
    private val eventBus: AzerBrowserDownloadIntegrationEventBus84,
    private val store: AzerBrowserDownloadIntegrationStore84
) {

    fun addDownload(
        url: String,
        fileName: String
    ): String? {
        return controller.add(url, fileName)
    }

    fun start() {
        controller.startQueue()
    }

    fun snapshot(): AzerBrowserDownloadIntegrationSnapshot84 {
        return controller.snapshot()
    }

    fun getDownload(
        id: String
    ): AzerBrowserDownloadIntegrationItem84? {
        return controller.get(id)
    }

    fun subscribe(
        listener: AzerBrowserDownloadIntegrationListener84
    ) {
        eventBus.subscribe(listener)
    }

    fun unsubscribe(
        listener: AzerBrowserDownloadIntegrationListener84
    ) {
        eventBus.unsubscribe(listener)
    }

    fun getAll(): List<AzerBrowserDownloadIntegrationItem84> {
        return store.all()
    }
}
