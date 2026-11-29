package com.azer.browser

class AzerBrowserPageLifecycleFacade64(
    private val service: AzerBrowserPageLifecycleService64
) {

    fun start(tabId: String, url: String): Boolean {
        return service.begin(tabId, url)
    }

    fun stop(tabId: String): Boolean {
        return service.end(tabId)
    }

    fun reset(tabId: String) {
        service.resetPage(tabId)
    }

    fun remove(tabId: String) {
        service.removePage(tabId)
    }

    fun clear() {
        service.removeAllPages()
    }

    fun state(tabId: String): AzerBrowserPageLifecycleState64? {
        return service.getPage(tabId)
    }

    fun statistics(): AzerBrowserPageLifecycleSnapshot64 {
        return service.getStatistics()
    }
}
