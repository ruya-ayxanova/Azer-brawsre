package com.azer.browser

class AzerBrowserPageStateRemover63(
    private val store: AzerBrowserPageStateStore63
) {
    fun remove(tabId: String) {
        store.remove(tabId)
    }

    fun removeAll() {
        store.clear()
    }
}
