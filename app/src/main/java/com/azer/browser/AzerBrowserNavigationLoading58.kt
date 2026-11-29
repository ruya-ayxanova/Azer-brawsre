package com.azer.browser

class AzerBrowserNavigationLoading58 {

    private val loadingTabs = mutableSetOf<String>()

    fun start(tabId: String) {
        loadingTabs.add(tabId)
    }

    fun finish(tabId: String) {
        loadingTabs.remove(tabId)
    }

    fun isLoading(tabId: String): Boolean {
        return loadingTabs.contains(tabId)
    }

    fun remove(tabId: String) {
        loadingTabs.remove(tabId)
    }

    fun clear() {
        loadingTabs.clear()
    }
}
