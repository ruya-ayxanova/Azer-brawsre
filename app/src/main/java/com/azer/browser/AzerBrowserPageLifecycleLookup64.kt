package com.azer.browser

class AzerBrowserPageLifecycleLookup64(
    private val store: AzerBrowserPageLifecycleStore64
) {

    fun get(tabId: String): AzerBrowserPageLifecycleState64? {
        return store.get(tabId)
    }

    fun isLoading(tabId: String): Boolean {
        return store.get(tabId)?.lifecycle ==
                AzerBrowserPageLifecycle64.LOADING
    }

    fun isFinished(tabId: String): Boolean {
        return store.get(tabId)?.lifecycle ==
                AzerBrowserPageLifecycle64.FINISHED
    }

    fun hasError(tabId: String): Boolean {
        return store.get(tabId)?.lifecycle ==
                AzerBrowserPageLifecycle64.FAILED
    }

    fun progress(tabId: String): Int {
        return store.get(tabId)?.progress ?: 0
    }
}
