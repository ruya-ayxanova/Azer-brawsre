package com.azer.browser

class AzerBrowserTabLifecycleStore60 {

    private val items = mutableMapOf<String, AzerBrowserTabLifecycle60>()

    fun add(item: AzerBrowserTabLifecycle60): Boolean {
        if (items.containsKey(item.tabId)) return false
        items[item.tabId] = item
        return true
    }

    fun get(id: String) = items[id]

    fun remove(id: String) = items.remove(id)

    fun all(): List<AzerBrowserTabLifecycle60> =
        items.values.toList()

    fun contains(id: String) = items.containsKey(id)

    fun size() = items.size

    fun clear() = items.clear()
}
