package com.azer.browser

class AzerBrowserTabLifecycleManager60(
    registry: AzerBrowserTabWebViewRegistry56
) {

    private val coordinator =
        AzerBrowserTabLifecycleCoordinator60(registry)

    fun register(id: String): Boolean =
        coordinator.register(id)

    fun activate(id: String): Boolean =
        coordinator.activate(id)

    fun background(id: String): Boolean =
        coordinator.background(id)

    fun pause(id: String): Boolean =
        coordinator.pause(id)

    fun close(id: String): Boolean =
        coordinator.close(id)

    fun getActiveId(): String? =
        coordinator.getActiveId()

    fun getAll(): List<AzerBrowserTabLifecycle60> =
        coordinator.getAll()

    fun destroy() =
        coordinator.destroy()
}
