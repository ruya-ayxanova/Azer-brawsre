package com.azer.browser

class AzerBrowserTabContentLookup57(
    private val store: AzerBrowserTabContentStore57
) {

    fun find(tabId: String): AzerBrowserTabContent57? {
        return store.get(tabId)
    }

    fun findByUrl(url: String): List<AzerBrowserTabContent57> {
        return store.all().filter {
            it.url == url
        }
    }

    fun findLoadingTabs(): List<AzerBrowserTabContent57> {
        return store.all().filter {
            it.isLoading
        }
    }
}
