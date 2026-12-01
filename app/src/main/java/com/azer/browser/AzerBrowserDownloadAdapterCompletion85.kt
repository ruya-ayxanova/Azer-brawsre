package com.azer.browser

class AzerBrowserDownloadAdapterCompletion85(
    private val registry: AzerBrowserDownloadAdapterRegistry85,
    private val eventBus: AzerBrowserDownloadAdapterEventBus85
) {

    fun complete(
        result: AzerBrowserDownloadAdapterResult85
    ): Boolean {

        val task = registry.get(result.id) ?: return false

        if (task.state != AzerBrowserDownloadAdapterState85.RUNNING) {
            return false
        }

        task.downloadedBytes = result.downloadedBytes
        task.totalBytes = result.totalBytes
        task.filePath = result.filePath
        task.error = result.error

        task.state =
            if (result.success) {
                AzerBrowserDownloadAdapterState85.COMPLETED
            } else {
                AzerBrowserDownloadAdapterState85.FAILED
            }

        if (result.success) {
            eventBus.emit(
                AzerBrowserDownloadAdapterEvent85.Completed(result)
            )
        } else {
            eventBus.emit(
                AzerBrowserDownloadAdapterEvent85.Failed(result)
            )
        }

        return true
    }
}
