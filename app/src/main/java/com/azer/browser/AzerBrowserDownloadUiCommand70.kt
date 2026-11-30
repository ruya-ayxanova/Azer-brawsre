package com.azer.browser

sealed class AzerBrowserDownloadUiCommand70 {

    data object Refresh :
        AzerBrowserDownloadUiCommand70()

    data class ChangeFilter(
        val filter: AzerBrowserDownloadUiFilter70
    ) : AzerBrowserDownloadUiCommand70()

    data class Open(
        val downloadId: Long
    ) : AzerBrowserDownloadUiCommand70()

    data class Delete(
        val downloadId: Long
    ) : AzerBrowserDownloadUiCommand70()

    data class Search(
        val query: String
    ) : AzerBrowserDownloadUiCommand70()

    data object DeleteCompleted :
        AzerBrowserDownloadUiCommand70()
}
