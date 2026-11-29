package com.azer.browser

class AzerBrowserTabContentCoordinator57(
    private val webViewRegistry: AzerBrowserTabWebViewRegistry56
) {

    val store = AzerBrowserTabContentStore57()
    val events = AzerBrowserTabContentEventBus57()

    private val factory = AzerBrowserTabContentFactory57()
    private val updater = AzerBrowserTabContentUpdater57(store)
    private val switcher = AzerBrowserTabContentSwitcher57(webViewRegistry)
    private val loadingTracker =
        AzerBrowserTabContentLoadingTracker57(updater)

    private val titleTracker =
        AzerBrowserTabContentTitleTracker57(updater)

    private val urlTracker =
        AzerBrowserTabContentUrlTracker57(updater)

    fun create(tabId: String): AzerBrowserTabContent57? {
        if (tabId.isBlank() || store.contains(tabId)) return null

        val content = factory.create(tabId)
        store.put(content)

        events.publish(
            AzerBrowserTabContentEvent57.ContentCreated(tabId)
        )

        return content
    }

    fun switchTab(tabId: String): Boolean {
        if (!store.contains(tabId)) return false
        if (!switcher.switchTo(tabId)) return false

        events.publish(
            AzerBrowserTabContentEvent57.TabSwitched(tabId)
        )

        return true
    }

    fun updateUrl(tabId: String, url: String) {
        urlTracker.update(tabId, url)
        events.publish(
            AzerBrowserTabContentEvent57.ContentUpdated(tabId)
        )
    }

    fun updateTitle(tabId: String, title: String?) {
        titleTracker.update(tabId, title)
    }

    fun onLoading(tabId: String) {
        loadingTracker.started(tabId)
        events.publish(
            AzerBrowserTabContentEvent57.ContentLoading(tabId)
        )
    }

    fun onLoaded(tabId: String) {
        loadingTracker.finished(tabId)
        events.publish(
            AzerBrowserTabContentEvent57.ContentLoaded(tabId)
        )
    }

    fun remove(tabId: String): Boolean {
        if (store.remove(tabId) == null) return false

        if (switcher.getActiveTabId() == tabId) {
            switcher.clearActive()
        }

        events.publish(
            AzerBrowserTabContentEvent57.ContentRemoved(tabId)
        )

        return true
    }

    fun getContent(tabId: String): AzerBrowserTabContent57? {
        return store.get(tabId)
    }

    fun getActiveTabId(): String? {
        return switcher.getActiveTabId()
    }

    fun getAll(): List<AzerBrowserTabContent57> {
        return store.all()
    }

    fun count(): Int = store.size()

    fun destroy() {
        store.clear()
        switcher.clearActive()
        events.clear()
    }
}
