package com.azer.browser

class AzerBrowserPageLifecycleService64(
    private val coordinator: AzerBrowserPageLifecycleCoordinator64
) {

    fun begin(tabId: String, url: String): Boolean {
        return coordinator.start(tabId, url)
    }

    fun end(tabId: String): Boolean {
        return coordinator.stop(tabId)
    }

    fun resetPage(tabId: String) {
        coordinator.reset(tabId)
    }

    fun removePage(tabId: String) {
        coordinator.remove(tabId)
    }

    fun removeAllPages() {
        coordinator.clear()
    }

    fun getPage(tabId: String): AzerBrowserPageLifecycleState64? {
        return coordinator.get(tabId)
    }

    fun getStatistics(): AzerBrowserPageLifecycleSnapshot64 {
        return coordinator.statistics()
    }
}
