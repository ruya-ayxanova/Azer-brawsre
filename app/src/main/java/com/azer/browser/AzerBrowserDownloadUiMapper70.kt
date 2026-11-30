package com.azer.browser

class AzerBrowserDownloadUiMapper70 {

    fun map(
        item: AzerBrowserDownloadHistoryItem69
    ): AzerBrowserDownloadUiItem70 {

        val status = AzerBrowserDownloadStatusText69()
            .get(item.status, item.reason)

        return AzerBrowserDownloadUiItem70(
            id = item.id,
            name = item.fileName,
            url = item.uri ?: "",
            status = status,
            progress = item.progress,
            downloadedBytes = item.downloadedBytes,
            totalBytes = item.totalBytes,
            mimeType = item.mimeType,
            completed = item.isCompleted,
            failed = item.isFailed
        )
    }

    fun mapAll(
        items: List<AzerBrowserDownloadHistoryItem69>
    ): List<AzerBrowserDownloadUiItem70> {
        return items.map { map(it) }
    }
}
