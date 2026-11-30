package com.azer.browser

interface AzerBrowserDownloadUiCallbacks71 {

    fun onOpenDownload(id: Long)

    fun onDeleteDownload(id: Long)

    fun onRefreshDownloads()

    fun onFilterChanged(
        filter: AzerBrowserDownloadUiFilter70
    )

    fun onSearchChanged(query: String)

    fun onDeleteCompletedDownloads()
}
