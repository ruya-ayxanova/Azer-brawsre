package com.azer.browser

class AzerBrowserDownloadUiPresenter70 {

    private val search = AzerBrowserDownloadHistorySearch69()
    private val sorter = AzerBrowserDownloadUiSorter70()

    fun search(
        items: List<AzerBrowserDownloadUiItem70>,
        query: String
    ): List<AzerBrowserDownloadUiItem70> {

        val converted = items.map {
            AzerBrowserDownloadHistoryItem69(
                id = it.id,
                title = it.name,
                fileName = it.name,
                uri = it.url,
                mimeType = it.mimeType,
                status = if (it.completed) 8
                else if (it.failed) 16
                else 2,
                totalBytes = it.totalBytes,
                downloadedBytes = it.downloadedBytes,
                createdAt = it.id,
                reason = 0
            )
        }

        val filtered = search.search(converted, query)
        val allowedIds = filtered.map { it.id }.toSet()

        return items.filter { it.id in allowedIds }
    }

    fun newest(items: List<AzerBrowserDownloadUiItem70>) =
        sorter.newest(items)

    fun alphabetical(items: List<AzerBrowserDownloadUiItem70>) =
        sorter.alphabetical(items)

    fun largest(items: List<AzerBrowserDownloadUiItem70>) =
        sorter.largest(items)

    fun completedFirst(items: List<AzerBrowserDownloadUiItem70>) =
        sorter.completedFirst(items)
}
