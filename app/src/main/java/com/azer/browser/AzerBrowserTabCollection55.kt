package com.azer.browser

class AzerBrowserTabCollection55 {

    private val tabs = mutableListOf<AzerBrowserTab55>()

    fun add(tab: AzerBrowserTab55) {
        tabs.add(tab)
    }

    fun remove(id: String): Boolean {
        return tabs.removeAll { it.id == id }
    }

    fun get(id: String): AzerBrowserTab55? {
        return tabs.find { it.id == id }
    }

    fun getAll(): List<AzerBrowserTab55> {
        return tabs.toList()
    }

    fun count(): Int {
        return tabs.size
    }

    fun clear() {
        tabs.clear()
    }

    fun isEmpty(): Boolean {
        return tabs.isEmpty()
    }
}
