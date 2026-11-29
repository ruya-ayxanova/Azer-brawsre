package com.azer.browser

class AzerBrowserPageLifecycleRemover64(
    private val store: AzerBrowserPageLifecycleStore64
) {

    fun remove(tabId: String) {
        store.remove(tabId)
    }

    fun removeAll() {
        store.clear()
    }
}
