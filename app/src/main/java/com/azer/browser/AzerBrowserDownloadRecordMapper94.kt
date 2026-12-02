package com.azer.browser

object AzerBrowserDownloadRecordMapper94 {

    fun fromRecord(
        record: AzerBrowserUnifiedDownloadRecord80
    ): AzerBrowserDownloadPersistentRecord94 {
        return AzerBrowserDownloadPersistentRecord94(
            id = record.id,
            url = record.url,
            fileName = record.fileName,
            destinationPath = record.destinationPath,
            mimeType = record.mimeType,
            status = record.status.name,
            downloadedBytes = record.downloadedBytes,
            totalBytes = record.totalBytes,
            createdAt = record.createdAt,
            updatedAt = record.updatedAt,
            error = record.error
        )
    }

    fun toRecord(
        record: AzerBrowserDownloadPersistentRecord94
    ): AzerBrowserUnifiedDownloadRecord80? {
        val status = try {
            AzerBrowserUnifiedDownloadStatus80.valueOf(record.status)
        } catch (_: IllegalArgumentException) {
            return null
        }

        return AzerBrowserUnifiedDownloadRecord80(
            id = record.id,
            url = record.url,
            fileName = record.fileName,
            destinationPath = record.destinationPath,
            mimeType = record.mimeType,
            status = status,
            downloadedBytes = record.downloadedBytes,
            totalBytes = record.totalBytes,
            createdAt = record.createdAt,
            updatedAt = record.updatedAt,
            error = record.error
        )
    }
}
