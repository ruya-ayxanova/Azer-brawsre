package com.azer.browser

class AzerBrowserDownloadQueueRuntimeController87(
    private val facade: AzerBrowserDownloadIntegrationFacade84,
    private val cancelHandler: AzerBrowserDownloadQueueRuntimeCancel87,
    private val monitor: AzerBrowserDownloadQueueRuntimeMonitor87,
    private val registration: AzerBrowserDownloadQueueRuntimeRegistration87
) {

    fun initialize() {
        registration.register()
        facade.start()
    }

    fun add(url: String, fileName: String): String? {
        return facade.addDownload(url, fileName)
    }

    fun cancel(id: String): Boolean {
        return cancelHandler.cancel(id)
    }

    fun snapshot(): AzerBrowserDownloadQueueRuntimeSnapshot87 {
        return monitor.snapshot()
    }

    fun release() {
        registration.unregister()
    }
}
