package com.azer.browser

class AzerBrowserPageStateUpdater63(
    private val store: AzerBrowserPageStateStore63
) {

    fun started(tabId: String, url: String) {
        val old = store.get(tabId)
            ?: AzerBrowserPageState63(tabId)

        store.put(
            old.copy(
                url = url,
                loading = true,
                progress = 0,
                error = null,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    fun progress(tabId: String, value: Int) {
        val old = store.get(tabId) ?: return

        store.put(
            old.copy(
                progress = value.coerceIn(0, 100),
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    fun title(tabId: String, title: String) {
        val old = store.get(tabId) ?: AzerBrowserPageState63(tabId)

        store.put(
            old.copy(
                title = title,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    fun finished(tabId: String, url: String) {
        val old = store.get(tabId)
            ?: AzerBrowserPageState63(tabId)

        store.put(
            old.copy(
                url = url,
                loading = false,
                progress = 100,
                error = null,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    fun failed(tabId: String, message: String) {
        val old = store.get(tabId)
            ?: AzerBrowserPageState63(tabId)

        store.put(
            old.copy(
                loading = false,
                error = message,
                updatedAt = System.currentTimeMillis()
            )
        )
    }
}
