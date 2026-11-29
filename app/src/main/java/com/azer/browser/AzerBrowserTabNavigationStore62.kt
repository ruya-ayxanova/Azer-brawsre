package com.azer.browser

class AzerBrowserTabNavigationStore62 {

    private val states =
        LinkedHashMap<String, AzerBrowserTabNavigationState62>()

    fun put(state: AzerBrowserTabNavigationState62) {
        states[state.tabId] = state
    }

    fun get(tabId: String): AzerBrowserTabNavigationState62? {
        return states[tabId]
    }

    fun remove(tabId: String) {
        states.remove(tabId)
    }

    fun all(): List<AzerBrowserTabNavigationState62> {
        return states.values.toList()
    }

    fun clear() {
        states.clear()
    }
}
