package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabWebViewLookup56(
    private val registry: AzerBrowserTabWebViewRegistry56
) {
    fun find(tabId: String): WebView? {
        return registry.get(tabId)
    }

    fun exists(tabId: String): Boolean {
        return registry.contains(tabId)
    }

    fun findAll(): List<WebView> {
        return registry.all().map { it.webView }
    }
}
