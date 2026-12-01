package com.azer.browser

object AzerBrowserUnifiedDownloadStateUpdater80 {

    fun update(
        old: AzerBrowserUnifiedDownloadRecord80,
        status: AzerBrowserUnifiedDownloadStatus80,
        downloaded: Long = old.downloadedBytes,
        total: Long = old.totalBytes,
        error: String? = null
    ): AzerBrowserUnifiedDownloadRecord80 {

        return old.copy(
            status = status,
            downloadedBytes = downloaded.coerceAtLeast(0),
            totalBytes = total,
            updatedAt = System.currentTimeMillis(),
            error = error
        )
    }
}
