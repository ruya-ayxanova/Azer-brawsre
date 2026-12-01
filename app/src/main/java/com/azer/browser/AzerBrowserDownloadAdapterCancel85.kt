package com.azer.browser

class AzerBrowserDownloadAdapterCancel85(
    private val engine: AzerBrowserDownloadAdapterEngine85,
    private val registry: AzerBrowserDownloadAdapterRegistry85,
    private val eventBus: AzerBrowserDownloadAdapterEventBus85
) {

    fun cancel(id: String): Boolean {

        val task = registry.get(id) ?: return false

        if (task.state != AzerBrowserDownloadAdapterState85.RUNNING) {
            return false
        }

        val cancelled = try {
            engine.cancel(id)
        } catch (_: Exception) {
            false
        }

        if (!cancelled) return false

        task.state = AzerBrowserDownloadAdapterState85.CANCELLED

        eventBus.emit(
            AzerBrowserDownloadAdapterEvent85.Cancelled(id)
        )

        return true
    }
}
