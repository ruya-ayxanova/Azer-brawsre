package com.azer.browser

class AzerBrowserDownloadHistoryFilter69 {

    fun completed(
        items: List<AzerBrowserDownloadHistoryItem69>
    ) = items.filter { it.isCompleted }

    fun running(
        items: List<AzerBrowserDownloadHistoryItem69>
    ) = items.filter { it.isRunning }

    fun failed(
        items: List<AzerBrowserDownloadHistoryItem69>
    ) = items.filter { it.isFailed }

    fun byName(
        items: List<AzerBrowserDownloadHistoryItem69>,
        query: String
    ): List<AzerBrowserDownloadHistoryItem69> {
        if (query.isBlank()) return items

        return items.filter {
            it.title.contains(query, true) ||
            it.fileName.contains(query, true)
        }
    }

    fun byMime(
        items: List<AzerBrowserDownloadHistoryItem69>,
        mime: String
    ) = items.filter {
        it.mimeType.startsWith(mime, true)
    }
}
