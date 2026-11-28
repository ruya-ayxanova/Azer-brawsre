package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabWebViewDetacher56(
    private val registry: AzerBrowserTabWebViewRegistry56
) {
    fun detach(tabId: String): WebView? {
        return registry.remove(tabId)?.webView
    }
}
