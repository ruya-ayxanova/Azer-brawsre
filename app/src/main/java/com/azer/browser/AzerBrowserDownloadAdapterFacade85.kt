package com.azer.browser

class AzerBrowserDownloadAdapterFacade85(
    private val controller: AzerBrowserDownloadAdapterController85,
    private val eventBus: AzerBrowserDownloadAdapterEventBus85
) {

    fun start(
        id: String,
        url: String,
        fileName: String,
        headers: Map<String, String> = emptyMap()
    ): Boolean {

        val request =
            AzerBrowserDownloadAdapterRequest85(
                id = id,
                url = url,
                fileName = fileName,
                headers = headers
            )

        return controller.start(request)
    }

    fun cancel(id: String): Boolean {
        return controller.cancel(id)
    }

    fun getTask(
        id: String
    ): AzerBrowserDownloadAdapterTask85? {
        return controller.get(id)
    }

    fun getRunning(): List<AzerBrowserDownloadAdapterTask85> {
        return controller.getRunning()
    }

    fun getAll(): List<AzerBrowserDownloadAdapterTask85> {
        return controller.getAll()
    }

    fun subscribe(
        listener: (AzerBrowserDownloadAdapterEvent85) -> Unit
    ) {
        eventBus.subscribe(listener)
    }

    fun unsubscribe(
        listener: (AzerBrowserDownloadAdapterEvent85) -> Unit
    ) {
        eventBus.unsubscribe(listener)
    }
}
