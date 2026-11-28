package com.azer.browser

class AzerBrowserTabWebViewCleanup56(
    private val registry: AzerBrowserTabWebViewRegistry56,
    private val lifecycle: AzerBrowserTabWebViewLifecycle56
) {
    fun cleanup(tabId: String): Boolean {
        val entry = registry.remove(tabId) ?: return false
        lifecycle.destroy(entry.webView)
        return true
    }

    fun cleanupAll() {
        registry.all().forEach {
            lifecycle.destroy(it.webView)
        }
        registry.clear()
    }
}
