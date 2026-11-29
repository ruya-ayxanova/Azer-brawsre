package com.azer.browser

class AzerBrowserTabNavigationSynchronizer59(
    private val store: AzerBrowserTabSessionStore59,
    private val content: AzerBrowserTabContentFacade57
) {
    fun syncUrl(id: String, url: String) {
        store.get(id)?.url = url
        content.updateUrl(id, url)
    }

    fun syncTitle(id: String, title: String) {
        store.get(id)?.title = title
        content.updateTitle(id, title)
    }

    fun syncLoading(id: String, loading: Boolean) {
        store.get(id)?.isLoading = loading

        if (loading) content.loading(id)
        else content.loaded(id)
    }
}
