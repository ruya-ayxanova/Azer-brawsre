package com.azer.browser

class AzerBrowserDownloadFileInfoBuilder69 {

    private val statusText = AzerBrowserDownloadStatusText69()

    fun build(
        item: AzerBrowserDownloadHistoryItem69,
        exists: Boolean
    ): AzerBrowserDownloadFileInfo69 {

        return AzerBrowserDownloadFileInfo69(
            id = item.id,
            name = item.fileName,
            mime = item.mimeType,
            size = item.totalBytes,
            downloaded = item.downloadedBytes,
            uri = item.uri,
            statusText = statusText.get(
                item.status,
                item.reason
            ),
            progress = item.progress,
            completed = item.isCompleted,
            exists = exists
        )
    }
}
