package com.azer.browser

import android.webkit.WebView

class AzerBrowserPageIntegration63(
    private val manager: AzerBrowserPageManager63,
    private val navigation: AzerBrowserTabNavigationCommandHandler62
) {
    fun attach(tabId: String, webView: WebView) {
        manager.attach(tabId, webView)
    }

    fun open(tabId: String, url: String): Boolean {
        return navigation.load(tabId, url)
    }

    fun back(tabId: String): Boolean {
        return navigation.back(tabId)
    }

    fun forward(tabId: String): Boolean {
        return navigation.forward(tabId)
    }

    fun reload(tabId: String): Boolean {
        return navigation.reload(tabId)
    }

    fun stop(tabId: String): Boolean {
        return navigation.stop(tabId)
    }

    fun detach(tabId: String) {
        manager.detach(tabId)
    }

    fun state(tabId: String): AzerBrowserPageState63? {
        return manager.getState(tabId)
    }
}
