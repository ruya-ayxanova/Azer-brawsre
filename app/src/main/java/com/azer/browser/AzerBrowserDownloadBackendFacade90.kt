package com.azer.browser

class AzerBrowserDownloadBackendFacade90(
    private val controller: AzerBrowserDownloadBackendController90,
    private val monitor: AzerBrowserDownloadBackendMonitor90,
    private val eventBus: AzerBrowserDownloadBackendEventBus90
) {

    fun start(
        request: AzerBrowserDownloadEngineBindingRequest89,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): AzerBrowserDownloadBackendResult90 {
        return controller.start(request, callback)
    }

    fun cancel(id: String): Boolean {
        return controller.cancel(id)
    }

    fun get(id: String): AzerBrowserDownloadBackendTask90? {
        return monitor.task(id)
    }

    fun all(): List<AzerBrowserDownloadBackendTask90> {
        return monitor.tasks()
    }

    fun activeCount(): Int {
        return monitor.activeCount()
    }

    fun subscribe(listener: AzerBrowserDownloadBackendListener90) {
        eventBus.subscribe(listener)
    }

    fun unsubscribe(listener: AzerBrowserDownloadBackendListener90) {
        eventBus.unsubscribe(listener)
    }
}
