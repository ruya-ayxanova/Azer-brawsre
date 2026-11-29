package com.azer.browser

class AzerBrowserTabContentSwitcher57(
    private val webViewRegistry: AzerBrowserTabWebViewRegistry56
) {

    private var activeTabId: String? = null

    fun switchTo(tabId: String): Boolean {
        if (!webViewRegistry.contains(tabId)) return false

        activeTabId = tabId
        return true
    }

    fun getActiveTabId(): String? {
        return activeTabId
    }

    fun clearActive() {
        activeTabId = null
    }
}
