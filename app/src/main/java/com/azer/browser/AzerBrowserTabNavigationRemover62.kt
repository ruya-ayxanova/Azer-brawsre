package com.azer.browser

class AzerBrowserTabNavigationRemover62(
    private val store: AzerBrowserTabNavigationStore62
) {
    fun remove(tabId: String) {
        store.remove(tabId)
    }

    fun removeAll() {
        store.clear()
    }
}
