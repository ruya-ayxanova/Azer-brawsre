package com.azer.browser

class AzerBrowserTabBindingStore61 {

    private val bindings =
        LinkedHashMap<String, AzerBrowserTabBinding61>()

    fun add(binding: AzerBrowserTabBinding61): Boolean {
        if (bindings.containsKey(binding.tabId)) return false

        bindings[binding.tabId] = binding
        return true
    }

    fun get(tabId: String): AzerBrowserTabBinding61? {
        return bindings[tabId]
    }

    fun remove(tabId: String): AzerBrowserTabBinding61? {
        return bindings.remove(tabId)
    }

    fun all(): List<AzerBrowserTabBinding61> {
        return bindings.values.toList()
    }

    fun clear() {
        bindings.clear()
    }

    fun size(): Int = bindings.size
}
