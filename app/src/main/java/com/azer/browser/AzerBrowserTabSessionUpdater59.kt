package com.azer.browser

class AzerBrowserTabSessionUpdater59(
    private val store: AzerBrowserTabSessionStore59
) {

    fun updateUrl(id: String, url: String) {
        store.get(id)?.url = url
    }

    fun updateTitle(id: String, title: String) {
        store.get(id)?.title = title
    }

    fun updateLoading(id: String, loading: Boolean) {
        store.get(id)?.isLoading = loading
    }

    fun updateProgress(id: String, progress: Int) {
        store.get(id)?.progress = progress.coerceIn(0, 100)
    }

    fun activate(id: String) {
        store.all().forEach {
            it.isActive = it.tabId == id
        }
    }
}
