package com.azer.browser

class AzerBrowserNavigationLoader58(
    private val registry: AzerBrowserTabWebViewRegistry56
) {

    fun load(tabId: String, url: String): Boolean {
        val webView = registry.get(tabId) ?: return false
        if (url.isBlank()) return false

        webView.loadUrl(url)
        return true
    }
}
