package com.azer.browser

class AzerBrowserTabNavigationLookup62(
    private val store: AzerBrowserTabNavigationStore62
) {
    fun find(tabId: String): AzerBrowserTabNavigationState62? =
        store.get(tabId)

    fun currentUrl(tabId: String): String? =
        store.get(tabId)?.currentUrl

    fun activeLoading(tabId: String): Boolean =
        store.get(tabId)?.loading == true
}
