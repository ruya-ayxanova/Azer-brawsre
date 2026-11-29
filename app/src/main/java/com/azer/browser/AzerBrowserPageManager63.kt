package com.azer.browser

import android.webkit.WebView

class AzerBrowserPageManager63(
    private val coordinator: AzerBrowserPageCoordinator63
) {
    fun attach(tabId: String, webView: WebView) {
        coordinator.connect(tabId, webView)
    }

    fun detach(tabId: String) {
        coordinator.disconnect(tabId)
    }

    fun getState(tabId: String): AzerBrowserPageState63? {
        return coordinator.state(tabId)
    }
}
