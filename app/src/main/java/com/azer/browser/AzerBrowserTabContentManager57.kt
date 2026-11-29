package com.azer.browser

class AzerBrowserTabContentManager57(
    private val webViewRegistry: AzerBrowserTabWebViewRegistry56
) {

    private val coordinator =
        AzerBrowserTabContentCoordinator57(webViewRegistry)

    fun createContent(tabId: String): AzerBrowserTabContent57? {
        return coordinator.create(tabId)
    }

    fun switchContent(tabId: String): Boolean {
        return coordinator.switchTab(tabId)
    }

    fun updateUrl(tabId: String, url: String) {
        coordinator.updateUrl(tabId, url)
    }

    fun updateTitle(tabId: String, title: String?) {
        coordinator.updateTitle(tabId, title)
    }

    fun onPageLoading(tabId: String) {
        coordinator.onLoading(tabId)
    }

    fun onPageLoaded(tabId: String) {
        coordinator.onLoaded(tabId)
    }

    fun removeContent(tabId: String): Boolean {
        return coordinator.remove(tabId)
    }

    fun getContent(tabId: String): AzerBrowserTabContent57? {
        return coordinator.getContent(tabId)
    }

    fun getActiveTabId(): String? {
        return coordinator.getActiveTabId()
    }

    fun getAllContents(): List<AzerBrowserTabContent57> {
        return coordinator.getAll()
    }

    fun getContentCount(): Int {
        return coordinator.count()
    }

    fun destroy() {
        coordinator.destroy()
    }
}
