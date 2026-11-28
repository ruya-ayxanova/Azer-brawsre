package com.azer.browser

class AzerBrowserTabWebViewValidator56(
    private val registry: AzerBrowserTabWebViewRegistry56,
    private val config: AzerBrowserTabWebViewConfig56
) {
    fun canCreate(tabId: String): Boolean {
        return tabId.isNotBlank() &&
                !registry.contains(tabId) &&
                registry.size() < config.maximumWebViews
    }

    fun canActivate(tabId: String): Boolean {
        return registry.contains(tabId)
    }

    fun canRemove(tabId: String): Boolean {
        return registry.contains(tabId)
    }
}
