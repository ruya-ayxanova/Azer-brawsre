package com.azer.browser

class AzerBrowserTabLifecycleCoordinator60(
    private val registry: AzerBrowserTabWebViewRegistry56,
    private val policy: AzerBrowserTabLifecycleMemoryPolicy60 =
        AzerBrowserTabLifecycleMemoryPolicy60()
) {

    val store = AzerBrowserTabLifecycleStore60()
    val events = AzerBrowserTabLifecycleEventBus60()

    private val factory = AzerBrowserTabLifecycleFactory60()
    private val updater = AzerBrowserTabLifecycleUpdater60(store)
    private val validator = AzerBrowserTabLifecycleValidator60(store)

    private val activeManager =
        AzerBrowserTabLifecycleActiveManager60(store, updater)

    private val backgroundManager =
        AzerBrowserTabLifecycleBackgroundManager60(store, updater)

    private val pauseManager =
        AzerBrowserTabLifecyclePauseManager60()

    private val memoryController =
        AzerBrowserTabLifecycleMemoryController60(registry, policy)

    private val cleaner =
        AzerBrowserTabLifecycleResourceCleaner60()

    private val removalManager =
        AzerBrowserTabLifecycleRemovalManager60(
            store,
            registry,
            cleaner
        )

    fun register(id: String): Boolean {
        if (!validator.canCreate(id)) return false

        val item = factory.create(id)
        if (!store.add(item)) return false

        events.publish(
            AzerBrowserTabLifecycleEvent60.Created(id)
        )

        return true
    }

    fun activate(id: String): Boolean {
        if (!validator.canActivate(id)) return false
        if (!activeManager.activate(id)) return false

        memoryController.processBackgroundTabs(id)

        events.publish(
            AzerBrowserTabLifecycleEvent60.Activated(id)
        )

        return true
    }

    fun background(id: String): Boolean {
        if (!backgroundManager.moveToBackground(id)) return false

        events.publish(
            AzerBrowserTabLifecycleEvent60.Backgrounded(id)
        )

        return true
    }

    fun pause(id: String): Boolean {
        if (!validator.canPause(id)) return false

        updater.pause(id)

        registry.get(id)?.onPause()

        events.publish(
            AzerBrowserTabLifecycleEvent60.Paused(id)
        )

        return true
    }

    fun close(id: String): Boolean {
        if (!validator.canClose(id)) return false

        val wasActive = activeManager.getActiveId() == id

        if (!removalManager.close(id)) return false

        if (wasActive) {
            activeManager.clearActive()
        }

        events.publish(
            AzerBrowserTabLifecycleEvent60.Closed(id)
        )

        return true
    }

    fun getActiveId(): String? = activeManager.getActiveId()

    fun getAll(): List<AzerBrowserTabLifecycle60> = store.all()

    fun destroy() {
        store.all().forEach { item ->
            registry.get(item.tabId)?.let {
                cleaner.clean(it)
            }
        }

        store.clear()
        events.clear()
        activeManager.clearActive()
    }
}
