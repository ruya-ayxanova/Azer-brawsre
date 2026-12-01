package com.azer.browser

class AzerBrowserDownloadIntegrationCompletion84(
    private val store: AzerBrowserDownloadIntegrationStore84,
    private val registry: AzerBrowserDownloadIntegrationRegistry84,
    private val eventBus: AzerBrowserDownloadIntegrationEventBus84
) {

    fun complete(result: AzerBrowserDownloadIntegrationResult84): Boolean {
        val item = store.get(result.id) ?: return false

        if (item.status != AzerBrowserDownloadIntegrationStatus84.RUNNING) {
            return false
        }

        registry.unregister(result.id)

        item.completedBytes = result.downloadedBytes
        item.totalBytes = result.totalBytes

        if (result.success) {
            item.status = AzerBrowserDownloadIntegrationStatus84.COMPLETED
            item.error = null

            eventBus.emit(
                AzerBrowserDownloadIntegrationEvent84.Completed(result.id)
            )
        } else {
            item.status = AzerBrowserDownloadIntegrationStatus84.FAILED
            item.error = result.message ?: "İndirme başarısız"

            eventBus.emit(
                AzerBrowserDownloadIntegrationEvent84.Failed(
                    result.id,
                    item.error ?: "İndirme başarısız"
                )
            )
        }

        return true
    }
}
