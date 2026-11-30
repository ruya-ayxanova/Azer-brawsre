package com.azer.browser

object AzerBrowserDownloadRecordMapper73 {

    fun map(
        source: AzerBrowserDownloadSource73
    ): AzerBrowserDownloadRecord73 {

        val status = when (source.status) {
            1 -> AzerBrowserDownloadRecordStatus73.PENDING
            2 -> AzerBrowserDownloadRecordStatus73.RUNNING
            4 -> AzerBrowserDownloadRecordStatus73.PAUSED
            8 -> AzerBrowserDownloadRecordStatus73.COMPLETED
            16 -> AzerBrowserDownloadRecordStatus73.FAILED
            else -> AzerBrowserDownloadRecordStatus73.UNKNOWN
        }

        val progress = if (source.totalBytes > 0L) {
            ((source.downloadedBytes.coerceAtLeast(0L) * 100L) /
                source.totalBytes).toInt().coerceIn(0, 100)
        } else {
            if (status == AzerBrowserDownloadRecordStatus73.COMPLETED) 100 else 0
        }

        return AzerBrowserDownloadRecord73(
            id = source.systemId,
            fileName = source.title.ifBlank { "Dosya" },
            sourceUrl = source.uri,
            localUri = source.localUri,
            mimeType = source.mimeType,
            status = status,
            progress = progress,
            downloadedBytes = source.downloadedBytes.coerceAtLeast(0L),
            totalBytes = source.totalBytes.coerceAtLeast(0L),
            reason = source.reason,
            updatedAt = source.lastModified
        )
    }
}
