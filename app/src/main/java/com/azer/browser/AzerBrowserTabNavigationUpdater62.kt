package com.azer.browser

class AzerBrowserTabNavigationUpdater62(
    private val store: AzerBrowserTabNavigationStore62
) {

    fun updateUrl(tabId: String, url: String) {
        val old = store.get(tabId)
            ?: AzerBrowserTabNavigationState62(tabId)

        store.put(
            old.copy(
                previousUrl = old.currentUrl.takeIf {
                    it.isNotBlank()
                },
                currentUrl = url,
                loading = true,
                progress = 0,
                lastUpdated = System.currentTimeMillis()
            )
        )
    }

    fun updateProgress(tabId: String, progress: Int) {
        val old = store.get(tabId) ?: return

        store.put(
            old.copy(
                progress = progress.coerceIn(0, 100),
                lastUpdated = System.currentTimeMillis()
            )
        )
    }

    fun finish(tabId: String) {
        val old = store.get(tabId) ?: return

        store.put(
            old.copy(
                loading = false,
                progress = 100,
                lastUpdated = System.currentTimeMillis()
            )
        )
    }

    fun setHistory(
        tabId: String,
        canGoBack: Boolean,
        canGoForward: Boolean
    ) {
        val old = store.get(tabId) ?: return

        store.put(
            old.copy(
                canGoBack = canGoBack,
                canGoForward = canGoForward,
                lastUpdated = System.currentTimeMillis()
            )
        )
    }
}
