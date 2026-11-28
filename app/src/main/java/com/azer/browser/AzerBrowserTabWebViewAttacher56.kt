package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabWebViewAttacher56(
    private val registry: AzerBrowserTabWebViewRegistry56
) {
    fun attach(tabId: String, webView: WebView): Boolean {
        return registry.register(tabId, webView)
    }

    fun isAttached(tabId: String): Boolean {
        return registry.contains(tabId)
    }
}
