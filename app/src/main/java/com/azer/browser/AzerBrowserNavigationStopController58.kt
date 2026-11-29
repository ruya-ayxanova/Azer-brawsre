package com.azer.browser

class AzerBrowserNavigationStopController58(
    private val registry: AzerBrowserTabWebViewRegistry56
) {

    fun stop(tabId: String): Boolean {
        val webView = registry.get(tabId) ?: return false

        webView.stopLoading()
        return true
    }
}
