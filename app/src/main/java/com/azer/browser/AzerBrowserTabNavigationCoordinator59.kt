package com.azer.browser

class AzerBrowserTabNavigationCoordinator59(
    val registry: AzerBrowserTabWebViewRegistry56
) {

    val store = AzerBrowserTabSessionStore59()

    val navigation = AzerBrowserTabNavigation59(registry)

    val events = AzerBrowserTabNavigationEventBus59()

    private val factory = AzerBrowserTabSessionFactory59()
    private val updater = AzerBrowserTabSessionUpdater59(store)
    private val tracker = AzerBrowserTabNavigationTracker59(store)

    private val content = AzerBrowserTabContentFacade57(registry)

    private val synchronizer =
        AzerBrowserTabNavigationSynchronizer59(store, content)

    fun registerTab(id: String, url: String = ""): Boolean {
        if (id.isBlank() || store.contains(id)) return false

        store.put(factory.create(id, url))
        content.create(id)

        if (url.isNotBlank()) {
            val result = navigation.open(id, url)

            if (result is AzerBrowserNavigationResult58.Failure) {
                return false
            }
        }

        events.emit(
            AzerBrowserTabNavigationEvent59.Opened(id, url)
        )

        return true
    }

    fun navigate(id: String, url: String): AzerBrowserNavigationResult58 {
        val result = navigation.open(id, url)

        if (result is AzerBrowserNavigationResult58.Success) {
            synchronizer.syncUrl(id, result.url)
        }

        return result
    }

    fun activate(id: String): Boolean {
        if (!store.contains(id)) return false

        updater.activate(id)
        content.switchTab(id)

        events.emit(
            AzerBrowserTabNavigationEvent59.Switched(id)
        )

        return true
    }

    fun pageStarted(id: String, url: String) {
        tracker.pageStarted(id, url)
        synchronizer.syncLoading(id, true)

        events.emit(
            AzerBrowserTabNavigationEvent59.Loading(id)
        )
    }

    fun pageFinished(id: String, url: String) {
        tracker.pageFinished(id, url)
        synchronizer.syncUrl(id, url)
        synchronizer.syncLoading(id, false)

        events.emit(
            AzerBrowserTabNavigationEvent59.Finished(id, url)
        )
    }

    fun pageTitle(id: String, title: String?) {
        tracker.title(id, title)
        synchronizer.syncTitle(id, title.orEmpty())
    }

    fun updateProgress(id: String, progress: Int) {
        tracker.progress(id, progress)
    }

    fun closeTab(id: String): Boolean {
        if (!store.contains(id)) return false

        navigation.stop(id)
        content.remove(id)
        store.remove(id)

        events.emit(
            AzerBrowserTabNavigationEvent59.Closed(id)
        )

        return true
    }

    fun getTab(id: String): AzerBrowserTabSession59? {
        return store.get(id)
    }

    fun getAllTabs(): List<AzerBrowserTabSession59> {
        return store.all()
    }

    fun destroy() {
        navigation.destroy()
        content.destroy()
        store.clear()
        events.clear()
    }
}
