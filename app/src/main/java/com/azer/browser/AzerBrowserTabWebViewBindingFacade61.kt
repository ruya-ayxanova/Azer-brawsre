package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabWebViewBindingFacade61(
    private val coordinator:
        AzerBrowserTabWebViewBindingCoordinator61
) {

    fun connect(tabId: String, webView: WebView): Boolean {
        return coordinator.attach(tabId, webView)
    }

    fun openTab(tabId: String): Boolean {
        return coordinator.activate(tabId)
    }

    fun closeTab(tabId: String): Boolean {
        return coordinator.closeTab(tabId)
    }

    fun getWebView(tabId: String): WebView? {
        return coordinator.getWebView(tabId)
    }

    fun hideAllTabs() {
        coordinator.hideAll()
    }
}
