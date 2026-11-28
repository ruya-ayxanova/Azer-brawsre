package com.azer.browser

class AzerBrowserTabUpdater55(
    private val collection: AzerBrowserTabCollection55
) {

    fun updateUrl(id: String, url: String): Boolean {
        val tab = collection.get(id) ?: return false
        tab.url = url
        return true
    }

    fun updateTitle(id: String, title: String): Boolean {
        val tab = collection.get(id) ?: return false
        tab.title = title.ifBlank { "Yeni sekme" }
        return true
    }

    fun updateProgress(id: String, progress: Int): Boolean {
        val tab = collection.get(id) ?: return false
        tab.progress = progress.coerceIn(0, 100)
        tab.isLoading = tab.progress < 100
        return true
    }

    fun setLoading(id: String, loading: Boolean): Boolean {
        val tab = collection.get(id) ?: return false
        tab.isLoading = loading
        return true
    }
}
