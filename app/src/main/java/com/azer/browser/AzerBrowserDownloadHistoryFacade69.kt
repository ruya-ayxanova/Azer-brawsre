package com.azer.browser

import android.content.Context

class AzerBrowserDownloadHistoryFacade69(
    context: Context
) {

    private val manager =
        AzerBrowserDownloadHistoryManager69(context)

    fun getAll() =
        manager.all()

    fun getCompleted() =
        manager.completed()

    fun getRunning() =
        manager.running()

    fun getFailed() =
        manager.failed()

    fun search(query: String) =
        manager.search(query)

    fun sortNewest() =
        manager.newest()

    fun sortLargest() =
        manager.largest()

    fun sortAlphabetically() =
        manager.alphabetical()

    fun statistics() =
        manager.statistics()

    fun openFile(id: Long): Boolean =
        manager.open(id)

    fun deleteDownload(id: Long): Boolean =
        manager.delete(id)

    fun fileExists(id: Long): Boolean =
        manager.exists(id)
}
