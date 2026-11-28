package com.azer.browser

class AzerBrowserTabWebViewActiveController56(
    private val registry: AzerBrowserTabWebViewRegistry56
) {
    fun setActive(tabId: String): Boolean {
        if (!registry.contains(tabId)) return false

        registry.all().forEach {
            it.isActive = it.tabId == tabId
        }

        return true
    }

    fun getActiveTabId(): String? {
        return registry.all().firstOrNull { it.isActive }?.tabId
    }
}
