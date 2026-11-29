package com.azer.browser

class AzerBrowserPageLifecycleUpdater64(
    private val store: AzerBrowserPageLifecycleStore64
) {

    fun started(tabId: String, url: String) {
        val old = store.get(tabId)
            ?: AzerBrowserPageLifecycleState64(tabId)

        store.put(
            old.copy(
                lifecycle = AzerBrowserPageLifecycle64.LOADING,
                url = url,
                progress = 0,
                errorMessage = null,
                startedAt = System.currentTimeMillis(),
                finishedAt = 0L
            )
        )
    }

    fun progress(tabId: String, value: Int) {
        val old = store.get(tabId) ?: return

        store.put(
            old.copy(
                lifecycle = AzerBrowserPageLifecycle64.LOADING,
                progress = value.coerceIn(0, 100)
            )
        )
    }

    fun title(tabId: String, title: String) {
        val old = store.get(tabId)
            ?: AzerBrowserPageLifecycleState64(tabId)

        store.put(old.copy(title = title))
    }

    fun finished(tabId: String, url: String) {
        val old = store.get(tabId)
            ?: AzerBrowserPageLifecycleState64(tabId)

        store.put(
            old.copy(
                lifecycle = AzerBrowserPageLifecycle64.FINISHED,
                url = url,
                progress = 100,
                errorMessage = null,
                finishedAt = System.currentTimeMillis()
            )
        )
    }

    fun failed(tabId: String, message: String) {
        val old = store.get(tabId)
            ?: AzerBrowserPageLifecycleState64(tabId)

        store.put(
            old.copy(
                lifecycle = AzerBrowserPageLifecycle64.FAILED,
                errorMessage = message,
                finishedAt = System.currentTimeMillis()
            )
        )
    }

    fun stopped(tabId: String) {
        val old = store.get(tabId) ?: return

        store.put(
            old.copy(
                lifecycle = AzerBrowserPageLifecycle64.STOPPED
            )
        )
    }

    fun reset(tabId: String) {
        store.put(
            AzerBrowserPageLifecycleState64(tabId)
        )
    }
}
