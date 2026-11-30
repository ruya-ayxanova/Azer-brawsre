package com.azer.browser

object AzerBrowserDownloadProgressMapper74 {

    fun map(
        record: AzerBrowserDownloadRecord73
    ): AzerBrowserDownloadProgressSnapshot74 {
        return AzerBrowserDownloadProgressSnapshot74(
            id = record.id,
            fileName = record.fileName,
            status = record.status,
            progress = record.progress.coerceIn(0, 100),
            downloadedBytes = record.downloadedBytes.coerceAtLeast(0L),
            totalBytes = record.totalBytes.coerceAtLeast(0L),
            updatedAt = record.updatedAt
        )
    }

    fun mapAll(
        records: List<AzerBrowserDownloadRecord73>
    ): List<AzerBrowserDownloadProgressSnapshot74> {
        return records.map(::map)
    }
}
