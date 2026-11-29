package com.azer.browser

class AzerBrowserNavigationForwardController58(
    private val registry: AzerBrowserTabWebViewRegistry56
) {

    fun goForward(tabId: String): Boolean {
        val webView = registry.get(tabId) ?: return false

        if (!webView.canGoForward()) return false

        webView.goForward()
        return true
    }
}
