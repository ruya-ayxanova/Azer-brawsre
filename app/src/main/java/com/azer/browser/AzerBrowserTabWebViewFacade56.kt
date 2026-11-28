package com.azer.browser

import android.content.Context
import android.webkit.WebView

class AzerBrowserTabWebViewFacade56(
    context: Context
) {
    private val coordinator =
        AzerBrowserTabWebViewCoordinator56(context)

    fun createTabWebView(tabId: String): WebView? {
        return coordinator.create(tabId)
    }

    fun activateTab(tabId: String): Boolean {
        return coordinator.activate(tabId)
    }

    fun getTabWebView(tabId: String): WebView? {
        return coordinator.getWebView(tabId)
    }

    fun closeTabWebView(tabId: String): Boolean {
        return coordinator.close(tabId)
    }

    fun getActiveTabId(): String? {
        return coordinator.getActiveTabId()
    }

    fun getWebViewCount(): Int {
        return coordinator.count()
    }

    fun destroyAll() {
        coordinator.destroyAll()
    }
}
