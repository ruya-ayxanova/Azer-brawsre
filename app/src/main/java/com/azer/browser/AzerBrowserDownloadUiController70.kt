package com.azer.browser

import android.content.Context

class AzerBrowserDownloadUiController70(
    context: Context
) {

    private val history =
        AzerBrowserDownloadHistoryFacade69(context)

    private val factory =
        AzerBrowserDownloadUiStateFactory70()

    private var currentFilter =
        AzerBrowserDownloadUiFilter70.ALL

    fun refresh(): AzerBrowserDownloadUiSnapshot70 {
        return try {
            factory.create(
                items = history.getAll(),
                filter = currentFilter
            )
        } catch (e: Exception) {
            factory.create(
                items = emptyList(),
                filter = currentFilter,
                error = e.message ?: "İndirme listesi alınamadı"
            )
        }
    }

    fun setFilter(
        filter: AzerBrowserDownloadUiFilter70
    ): AzerBrowserDownloadUiSnapshot70 {
        currentFilter = filter
        return refresh()
    }

    fun getFilter(): AzerBrowserDownloadUiFilter70 {
        return currentFilter
    }

    fun open(id: Long): Boolean {
        return history.openFile(id)
    }

    fun delete(id: Long): Boolean {
        return history.deleteDownload(id)
    }

    fun deleteAllCompleted(): Int {
        val completed = history.getCompleted()
        var count = 0

        completed.forEach {
            if (history.deleteDownload(it.id)) {
                count++
            }
        }

        return count
    }
}
