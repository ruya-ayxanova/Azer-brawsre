package com.azer.browser

class AzerBrowserPageLifecycleCoordinator64(
    private val manager: AzerBrowserPageLifecycleManager64,
    private val remover: AzerBrowserPageLifecycleRemover64,
    private val statistics: AzerBrowserPageLifecycleStatistics64
) {

    fun start(tabId: String, url: String): Boolean {
        return manager.start(tabId, url)
    }

    fun stop(tabId: String): Boolean {
        return manager.stop(tabId)
    }

    fun reset(tabId: String) {
        manager.reset(tabId)
    }

    fun remove(tabId: String) {
        remover.remove(tabId)
    }

    fun clear() {
        remover.removeAll()
    }

    fun statistics(): AzerBrowserPageLifecycleSnapshot64 {
        return statistics.snapshot()
    }

    fun get(tabId: String): AzerBrowserPageLifecycleState64? {
        return manager.get(tabId)
    }
}
