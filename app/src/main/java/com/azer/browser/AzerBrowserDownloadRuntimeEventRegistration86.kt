package com.azer.browser

class AzerBrowserDownloadRuntimeEventRegistration86(
    private val eventBus: AzerBrowserUnifiedDownloadEventBus80,
    private val bridge: AzerBrowserDownloadRuntimeEventBridge86
) {
    @Volatile
    private var registered = false

    @Synchronized
    fun register() {
        if (registered) return
        eventBus.subscribe(bridge)
        registered = true
    }

    @Synchronized
    fun unregister() {
        if (!registered) return
        eventBus.unsubscribe(bridge)
        registered = false
    }

    fun isRegistered(): Boolean = registered
}
