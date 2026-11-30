package com.azer.browser

import android.content.Context

class AzerBrowserDownloadUiFacade70(
    context: Context
) {

    private val manager =
        AzerBrowserDownloadUiManager70(context)

    fun refresh() =
        manager.refresh()

    fun showAll() =
        manager.setFilter(
            AzerBrowserDownloadUiFilter70.ALL
        )

    fun showDownloading() =
        manager.setFilter(
            AzerBrowserDownloadUiFilter70.DOWNLOADING
        )

    fun showCompleted() =
        manager.setFilter(
            AzerBrowserDownloadUiFilter70.COMPLETED
        )

    fun showFailed() =
        manager.setFilter(
            AzerBrowserDownloadUiFilter70.FAILED
        )

    fun search(query: String) =
        manager.search(query)

    fun sortNewest() =
        manager.sortNewest()

    fun sortAlphabetically() =
        manager.sortAlphabetically()

    fun sortLargest() =
        manager.sortLargest()

    fun sortCompletedFirst() =
        manager.sortCompletedFirst()

    fun openFile(id: Long) =
        manager.open(id)

    fun deleteDownload(id: Long) =
        manager.delete(id)

    fun deleteCompleted() =
        manager.deleteCompleted()

    fun getSnapshot() =
        manager.snapshot()
}
