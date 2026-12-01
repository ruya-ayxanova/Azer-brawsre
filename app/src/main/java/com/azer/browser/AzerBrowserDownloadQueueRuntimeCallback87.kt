package com.azer.browser

class AzerBrowserDownloadQueueRuntimeCallback87(
    private val item: AzerBrowserDownloadIntegrationItem84,
    private val callback: (AzerBrowserDownloadIntegrationResult84) -> Unit
) : AzerBrowserDownloadAdapterCallback85 {

    override fun onStarted(id: String) {
        item.status = AzerBrowserDownloadIntegrationStatus84.RUNNING
    }

    override fun onProgress(
        progress: AzerBrowserDownloadAdapterProgress85
    ) {
        item.completedBytes = progress.downloadedBytes
        item.totalBytes = progress.totalBytes
    }

    override fun onCompleted(
        result: AzerBrowserDownloadAdapterResult85
    ) {
        callback(
            AzerBrowserDownloadIntegrationResult84(
                id = result.id,
                success = true,
                message = result.filePath,
                downloadedBytes = result.downloadedBytes,
                totalBytes = result.totalBytes
            )
        )
    }

    override fun onFailed(
        result: AzerBrowserDownloadAdapterResult85
    ) {
        callback(
            AzerBrowserDownloadIntegrationResult84(
                id = result.id,
                success = false,
                message = result.error,
                downloadedBytes = result.downloadedBytes,
                totalBytes = result.totalBytes
            )
        )
    }

    override fun onCancelled(id: String) {
        item.status = AzerBrowserDownloadIntegrationStatus84.CANCELLED
        callback(
            AzerBrowserDownloadIntegrationResult84(
                id = id,
                success = false,
                message = "İndirme iptal edildi"
            )
        )
    }
}
