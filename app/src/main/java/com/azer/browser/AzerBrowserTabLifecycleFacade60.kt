package com.azer.browser

class AzerBrowserTabLifecycleFacade60(
    registry: AzerBrowserTabWebViewRegistry56
) {

    private val manager =
        AzerBrowserTabLifecycleManager60(registry)

    fun registerTab(id: String): Boolean =
        manager.register(id)

    fun activateTab(id: String): Boolean =
        manager.activate(id)

    fun backgroundTab(id: String): Boolean =
        manager.background(id)

    fun pauseTab(id: String): Boolean =
        manager.pause(id)

    fun closeTab(id: String): Boolean =
        manager.close(id)

    fun activeTabId(): String? =
        manager.getActiveId()

    fun tabs(): List<AzerBrowserTabLifecycle60> =
        manager.getAll()

    fun destroy() =
        manager.destroy()
}
