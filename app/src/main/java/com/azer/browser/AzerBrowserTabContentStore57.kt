package com.azer.browser

class AzerBrowserTabContentStore57 {

    private val contents =
        mutableMapOf<String, AzerBrowserTabContent57>()

    fun put(content: AzerBrowserTabContent57) {
        contents[content.tabId] = content
    }

    fun get(tabId: String): AzerBrowserTabContent57? {
        return contents[tabId]
    }

    fun remove(tabId: String): AzerBrowserTabContent57? {
        return contents.remove(tabId)
    }

    fun contains(tabId: String): Boolean {
        return contents.containsKey(tabId)
    }

    fun all(): List<AzerBrowserTabContent57> {
        return contents.values.toList()
    }

    fun clear() {
        contents.clear()
    }

    fun size(): Int = contents.size
}
