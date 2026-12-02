package com.azer.browser

class AzerBrowserDownloadPersistenceEventRegistration94(
    private val eventBus: AzerBrowserUnifiedDownloadEventBus80,
    private val observer: AzerBrowserDownloadPersistenceObserver94
) {

    private var registered = false

    @Synchronized
    fun register(): Boolean {
        if (registered) return false

        eventBus.subscribe(observer)
        registered = true
        return true
    }

    @Synchronized
    fun unregister(): Boolean {
        if (!registered) return false

        eventBus.unsubscribe(observer)
        registered = false
        return true
    }

    fun isRegistered(): Boolean = registered
}
