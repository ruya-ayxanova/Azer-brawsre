package com.azer.browser

class AzerBrowserTabNavigationRemover59(
    private val store: AzerBrowserTabSessionStore59,
    private val navigation: AzerBrowserTabNavigation59
) {
    fun remove(id: String): Boolean {
        if (!store.contains(id)) return false

        navigation.stop(id)
        store.remove(id)
        return true
    }

    fun clear() {
        store.all().forEach {
            navigation.stop(it.tabId)
        }
        store.clear()
    }
}
