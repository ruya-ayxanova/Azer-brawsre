package com.azer.browser

class AzerBrowserPageLifecycleStore64 {

    private val states =
        LinkedHashMap<String, AzerBrowserPageLifecycleState64>()

    fun put(state: AzerBrowserPageLifecycleState64) {
        states[state.tabId] = state
    }

    fun get(tabId: String): AzerBrowserPageLifecycleState64? {
        return states[tabId]
    }

    fun remove(tabId: String) {
        states.remove(tabId)
    }

    fun all(): List<AzerBrowserPageLifecycleState64> {
        return states.values.toList()
    }

    fun clear() {
        states.clear()
    }
}
