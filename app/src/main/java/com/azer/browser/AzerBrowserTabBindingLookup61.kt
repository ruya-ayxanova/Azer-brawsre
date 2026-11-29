package com.azer.browser

class AzerBrowserTabBindingLookup61(
    private val manager: AzerBrowserTabBindingManager61
) {

    fun findByTab(tabId: String): AzerBrowserTabBinding61? {
        return manager.get(tabId)
    }

    fun findByWebView(webViewId: String): AzerBrowserTabBinding61? {
        return manager.getAll().firstOrNull {
            it.webViewId == webViewId
        }
    }

    fun exists(tabId: String): Boolean {
        return findByTab(tabId) != null
    }
}
