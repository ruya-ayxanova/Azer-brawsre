package com.azer.browser

class AzerBrowserTabContentRemover57(
    private val store: AzerBrowserTabContentStore57
) {

    fun remove(tabId: String): Boolean {
        return store.remove(tabId) != null
    }

    fun removeAll() {
        store.clear()
    }
}
