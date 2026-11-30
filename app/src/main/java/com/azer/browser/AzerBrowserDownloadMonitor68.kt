
package com.azer.browser

class AzerBrowserDownloadMonitor68(
    private val query: AzerBrowserDownloadEngineQuery68
) {

    fun inspect(id: Long): AzerBrowserDownloadEngineInfo68? {
        return query.get(id)
    }

    fun progress(id: Long): AzerBrowserDownloadProgress67? {
        val info = inspect(id) ?: return null

        return AzerBrowserDownloadProgressCalculator67.calculate(
            id = id.toString(),
            downloaded = info.downloadedBytes.coerceAtLeast(0),
            total = info.totalBytes,
            speed = 0
        )
    }

    fun status(id: Long): AzerBrowserDownloadStatus67? {
        val info = inspect(id) ?: return null
        return AzerBrowserDownloadStatusMapper68.map(info.status)
    }
}
