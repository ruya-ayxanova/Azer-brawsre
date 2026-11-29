package com.azer.browser

class AzerBrowserPageLifecycleManager64(
    private val controller: AzerBrowserPageLifecycleController64,
    private val lookup: AzerBrowserPageLifecycleLookup64,
    private val policy: AzerBrowserPageLifecyclePolicy64
) {

    fun start(tabId: String, url: String): Boolean {
        if (!policy.canStart(lookup.get(tabId))) return false

        controller.start(tabId, url)
        return true
    }

    fun stop(tabId: String): Boolean {
        if (!policy.canStop(lookup.get(tabId))) return false

        controller.stop(tabId)
        return true
    }

    fun reset(tabId: String) {
        controller.reset(tabId)
    }

    fun get(tabId: String): AzerBrowserPageLifecycleState64? {
        return lookup.get(tabId)
    }
}
