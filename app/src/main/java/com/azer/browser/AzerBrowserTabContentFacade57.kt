package com.azer.browser

class AzerBrowserTabContentFacade57(
    webViewRegistry: AzerBrowserTabWebViewRegistry56
) {

    private val manager =
        AzerBrowserTabContentManager57(webViewRegistry)

    fun create(tabId: String): AzerBrowserTabContent57? {
        return manager.createContent(tabId)
    }

    fun switchTab(tabId: String): Boolean {
        return manager.switchContent(tabId)
    }

    fun updateUrl(tabId: String, url: String) {
        manager.updateUrl(tabId, url)
    }

    fun updateTitle(tabId: String, title: String?) {
        manager.updateTitle(tabId, title)
    }

    fun loading(tabId: String) {
        manager.onPageLoading(tabId)
    }

    fun loaded(tabId: String) {
        manager.onPageLoaded(tabId)
    }

    fun remove(tabId: String): Boolean {
        return manager.removeContent(tabId)
    }

    fun get(tabId: String): AzerBrowserTabContent57? {
        return manager.getContent(tabId)
    }

    fun activeTabId(): String? {
        return manager.getActiveTabId()
    }

    fun all(): List<AzerBrowserTabContent57> {
        return manager.getAllContents()
    }

    fun count(): Int {
        return manager.getContentCount()
    }

    fun destroy() {
        manager.destroy()
    }
}
