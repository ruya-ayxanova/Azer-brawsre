package com.azer.browser

class AzerBrowserNavigationBackController58(
    private val registry: AzerBrowserTabWebViewRegistry56
) {

    fun goBack(tabId: String): Boolean {
        val webView = registry.get(tabId) ?: return false

        if (!webView.canGoBack()) return false

        webView.goBack()
        return true
    }
}
