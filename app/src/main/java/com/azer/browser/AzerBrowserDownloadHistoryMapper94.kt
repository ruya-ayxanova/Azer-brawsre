package com.azer.browser

object AzerBrowserDownloadHistoryMapper94 {

    fun map(
        record: AzerBrowserUnifiedDownloadRecord80
    ): AzerBrowserDownloadHistoryEntry94 {

        val completedAt =
            if (record.status == AzerBrowserUnifiedDownloadStatus80.COMPLETED) {
                record.updatedAt
            } else {
                null
            }

        return AzerBrowserDownloadHistoryEntry94(
            id = record.id,
            fileName = record.fileName,
            url = record.url,
            destinationPath = record.destinationPath,
            status = record.status.name,
            downloadedBytes = record.downloadedBytes,
            totalBytes = record.totalBytes,
            completedAt = completedAt,
            error = record.error
        )
    }
}
