package com.azer.browser

class AzerBrowserPageStateStore63 {

    private val states =
        LinkedHashMap<String, AzerBrowserPageState63>()

    fun put(state: AzerBrowserPageState63) {
        states[state.tabId] = state
    }

    fun get(tabId: String): AzerBrowserPageState63? {
        return states[tabId]
    }

    fun remove(tabId: String) {
        states.remove(tabId)
    }

    fun all(): List<AzerBrowserPageState63> {
        return states.values.toList()
    }

    fun clear() {
        states.clear()
    }
}
