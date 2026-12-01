package com.azer.browser

class AzerBrowserDownloadAdapterProgressHandler85(
    private val registry: AzerBrowserDownloadAdapterRegistry85,
    private val eventBus: AzerBrowserDownloadAdapterEventBus85
) {

    fun update(
        id: String,
        downloaded: Long,
        total: Long
    ): Boolean {

        val task = registry.get(id) ?: return false

        if (task.state != AzerBrowserDownloadAdapterState85.RUNNING) {
            return false
        }

        task.downloadedBytes = downloaded.coerceAtLeast(0L)
        task.totalBytes = total

        val percent = if (total > 0L) {
            ((task.downloadedBytes * 100L) / total)
                .toInt()
                .coerceIn(0, 100)
        } else {
            0
        }

        eventBus.emit(
            AzerBrowserDownloadAdapterEvent85.Progress(
                id = id,
                downloaded = task.downloadedBytes,
                total = total,
                percent = percent
            )
        )

        return true
    }
}
