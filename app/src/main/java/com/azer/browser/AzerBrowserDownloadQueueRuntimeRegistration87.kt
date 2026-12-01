package com.azer.browser

class AzerBrowserDownloadQueueRuntimeRegistration87(
    private val facade: AzerBrowserDownloadIntegrationFacade84,
    private val bridge: AzerBrowserDownloadQueueRuntimeEventBridge87
) {
    @Volatile
    private var registered = false

    @Synchronized
    fun register() {
        if (registered) return
        facade.subscribe(bridge)
        registered = true
    }

    @Synchronized
    fun unregister() {
        if (!registered) return
        facade.unsubscribe(bridge)
        registered = false
    }

    fun isRegistered(): Boolean = registered
}
