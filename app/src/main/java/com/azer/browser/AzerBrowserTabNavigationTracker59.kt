package com.azer.browser

class AzerBrowserTabNavigationTracker59(
    private val store: AzerBrowserTabSessionStore59
) {
    fun pageStarted(id: String, url: String) {
        store.get(id)?.apply {
            this.url = url
            isLoading = true
            progress = 0
        }
    }

    fun pageFinished(id: String, url: String) {
        store.get(id)?.apply {
            this.url = url
            isLoading = false
            progress = 100
        }
    }

    fun progress(id: String, value: Int) {
        store.get(id)?.progress = value.coerceIn(0, 100)
    }

    fun title(id: String, value: String?) {
        store.get(id)?.title = value.orEmpty()
    }
}
