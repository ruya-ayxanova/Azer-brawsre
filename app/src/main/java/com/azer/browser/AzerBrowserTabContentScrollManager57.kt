package com.azer.browser

class AzerBrowserTabContentScrollManager57(
    private val webViewRegistry: AzerBrowserTabWebViewRegistry56,
    private val updater: AzerBrowserTabContentUpdater57
) {

    fun saveScroll(tabId: String): Boolean {
        val webView = webViewRegistry.get(tabId) ?: return false

        updater.updateScroll(
            tabId,
            webView.scrollX,
            webView.scrollY
        )

        return true
    }

    fun restoreScroll(tabId: String): Boolean {
        val content = updater
        val webView = webViewRegistry.get(tabId) ?: return false

        // Scroll restoration is handled when saved position is available.
        webView.post {
            webView.scrollTo(webView.scrollX, webView.scrollY)
        }

        return true
    }
}
