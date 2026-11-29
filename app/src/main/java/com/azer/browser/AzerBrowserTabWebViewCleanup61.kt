package com.azer.browser

class AzerBrowserTabWebViewCleanup61(
    private val controller:
        AzerBrowserTabWebViewBindingController61
) {

    fun cleanup(tabId: String): Boolean {
        val webView = controller.detach(tabId)
            ?: return false

        webView.stopLoading()
        webView.onPause()
        webView.clearHistory()
        webView.removeAllViews()
        webView.destroy()

        return true
    }

    fun cleanupAll(tabIds: List<String>) {
        tabIds.forEach { cleanup(it) }
    }
}
