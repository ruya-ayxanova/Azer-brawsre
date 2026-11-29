package com.azer.browser

class AzerBrowserTabNavigationStateProvider62(
    private val store: AzerBrowserTabNavigationStore62
) {

    fun getState(tabId: String):
            AzerBrowserTabNavigationState62? {
        return store.get(tabId)
    }

    fun getAllStates():
            List<AzerBrowserTabNavigationState62> {
        return store.all()
    }

    fun getCurrentUrl(tabId: String): String {
        return store.get(tabId)?.currentUrl ?: ""
    }

    fun isLoading(tabId: String): Boolean {
        return store.get(tabId)?.loading ?: false
    }
}
