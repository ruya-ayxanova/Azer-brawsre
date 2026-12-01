package com.azer.browser

class AzerBrowserDownloadIntegrationProgress84(
    private val store: AzerBrowserDownloadIntegrationStore84,
    private val eventBus: AzerBrowserDownloadIntegrationEventBus84
) {

    fun update(
        id: String,
        downloaded: Long,
        total: Long
    ): Boolean {
        val item = store.get(id) ?: return false

        if (item.status != AzerBrowserDownloadIntegrationStatus84.RUNNING) {
            return false
        }

        item.completedBytes = downloaded.coerceAtLeast(0L)
        item.totalBytes = total

        eventBus.emit(
            AzerBrowserDownloadIntegrationEvent84.Progress(
                id = id,
                downloaded = item.completedBytes,
                total = total
            )
        )

        return true
    }
}
