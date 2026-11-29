package com.azer.browser

class AzerBrowserNavigationCleanup58(
    private val progress: AzerBrowserNavigationProgress58,
    private val loading: AzerBrowserNavigationLoading58
) {

    fun removeTab(tabId: String) {
        progress.remove(tabId)
        loading.remove(tabId)
    }

    fun clear() {
        progress.clear()
        loading.clear()
    }
}
