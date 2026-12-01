package com.azer.browser

class AzerBrowserDownloadQueueSlotManager83(
    private val registry: AzerBrowserDownloadQueueSlotRegistry83,
    private val maxSlots: Int = 3
) {

    @Synchronized
    fun acquire(id: String): Boolean {
        if (registry.contains(id)) return false
        if (registry.count() >= maxSlots.coerceAtLeast(1)) return false

        return registry.acquire(id)
    }

    @Synchronized
    fun release(id: String): Boolean {
        return registry.release(id)
    }

    fun activeCount(): Int = registry.count()

    fun availableCount(): Int {
        return (maxSlots.coerceAtLeast(1) - registry.count())
            .coerceAtLeast(0)
    }

    fun activeIds(): List<String> = registry.ids()
}
