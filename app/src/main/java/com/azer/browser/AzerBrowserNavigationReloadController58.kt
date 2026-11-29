package com.azer.browser

class AzerBrowserNavigationReloadController58(
    private val registry: AzerBrowserTabWebViewRegistry56
) {

    fun reload(tabId: String): Boolean {
        val webView = registry.get(tabId) ?: return false

        webView.reload()
        return true
    }
}
