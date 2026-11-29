package com.azer.browser

class AzerBrowserTabContentUpdater57(
    private val store: AzerBrowserTabContentStore57
) {

    fun updateUrl(tabId: String, url: String) {
        val content = store.get(tabId) ?: return
        content.url = url
    }

    fun updateTitle(tabId: String, title: String) {
        val content = store.get(tabId) ?: return
        content.title = title
    }

    fun updateLoading(tabId: String, loading: Boolean) {
        val content = store.get(tabId) ?: return
        content.isLoading = loading
    }

    fun updateScroll(
        tabId: String,
        x: Int,
        y: Int
    ) {
        val content = store.get(tabId) ?: return
        content.scrollX = x
        content.scrollY = y
    }

    fun updateHtml(tabId: String, html: String?) {
        val content = store.get(tabId) ?: return
        content.html = html
    }
}
