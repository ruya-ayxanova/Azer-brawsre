package com.azer.browser

import android.webkit.WebView

class AzerBrowserPageFacade63(
    private val integration: AzerBrowserPageIntegration63
) {
    fun attach(tabId: String, webView: WebView) {
        integration.attach(tabId, webView)
    }

    fun open(tabId: String, url: String): Boolean {
        return integration.open(tabId, url)
    }

    fun back(tabId: String): Boolean {
        return integration.back(tabId)
    }

    fun forward(tabId: String): Boolean {
        return integration.forward(tabId)
    }

    fun reload(tabId: String): Boolean {
        return integration.reload(tabId)
    }

    fun stop(tabId: String): Boolean {
        return integration.stop(tabId)
    }

    fun detach(tabId: String) {
        integration.detach(tabId)
    }

    fun getState(tabId: String): AzerBrowserPageState63? {
        return integration.state(tabId)
    }
}
