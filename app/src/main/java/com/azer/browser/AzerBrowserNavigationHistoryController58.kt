package com.azer.browser

class AzerBrowserNavigationHistoryController58(
    private val registry: AzerBrowserTabWebViewRegistry56
) {

    fun canGoBack(tabId: String): Boolean {
        return registry.get(tabId)?.canGoBack() ?: false
    }

    fun canGoForward(tabId: String): Boolean {
        return registry.get(tabId)?.canGoForward() ?: false
    }

    fun getCurrentUrl(tabId: String): String? {
        return registry.get(tabId)?.url
    }

    fun getTitle(tabId: String): String? {
        return registry.get(tabId)?.title
    }
}
