package com.azer.browser

class AzerBrowserTabLifecycleRemovalManager60(
    private val store: AzerBrowserTabLifecycleStore60,
    private val registry: AzerBrowserTabWebViewRegistry56,
    private val cleaner: AzerBrowserTabLifecycleResourceCleaner60
) {

    fun close(id: String): Boolean {
        val item = store.get(id) ?: return false

        item.state = AzerBrowserTabLifecycleState60.CLOSING

        val webView = registry.remove(id)?.webView
        cleaner.clean(webView)

        item.state = AzerBrowserTabLifecycleState60.CLOSED
        store.remove(id)

        return true
    }
}
