package com.azer.browser

object AzerBrowserDownloadUiMapper96 {

    fun map(
        entry: AzerBrowserDownloadHistoryEntry94
    ): AzerBrowserDownloadUiItem96 {

        val progress = if (entry.totalBytes > 0) {
            ((entry.downloadedBytes * 100L) / entry.totalBytes)
                .coerceIn(0L, 100L)
                .toInt()
        } else {
            -1
        }

        return AzerBrowserDownloadUiItem96(
            id = entry.id,
            fileName = entry.fileName,
            url = entry.url,
            destinationPath = entry.destinationPath,
            status = entry.status,
            downloadedBytes = entry.downloadedBytes,
            totalBytes = entry.totalBytes,
            progress = progress,
            error = entry.error,
            updatedAt = entry.completedAt ?: System.currentTimeMillis()
        )
    }
}
