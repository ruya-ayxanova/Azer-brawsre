package com.azer.browser

class AzerBrowserPageStateLookup63(
    private val store: AzerBrowserPageStateStore63
) {
    fun get(tabId: String): AzerBrowserPageState63? {
        return store.get(tabId)
    }

    fun currentUrl(tabId: String): String {
        return store.get(tabId)?.url ?: ""
    }

    fun currentTitle(tabId: String): String {
        return store.get(tabId)?.title ?: ""
    }

    fun isLoading(tabId: String): Boolean {
        return store.get(tabId)?.loading ?: false
    }

    fun progress(tabId: String): Int {
        return store.get(tabId)?.progress ?: 0
    }
}
