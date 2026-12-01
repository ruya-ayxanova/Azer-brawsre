package com.azer.browser

class AzerBrowserDownloadQueueObserverRegistration83(
    private val eventBus: AzerBrowserUnifiedDownloadEventBus80,
    private val observer: AzerBrowserDownloadQueueRuntimeObserver83
) {

    @Volatile
    private var registered = false

    @Synchronized
    fun register() {
        if (registered) return

        eventBus.subscribe(observer)
        registered = true
    }

    @Synchronized
    fun unregister() {
        if (!registered) return

        eventBus.unsubscribe(observer)
        registered = false
    }

    fun isRegistered(): Boolean = registered
}
