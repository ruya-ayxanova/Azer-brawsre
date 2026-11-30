package com.azer.browser

import android.content.Context

class AzerBrowserDownloadHistoryController69(
    context: Context
) {

    private val query = AzerBrowserDownloadHistoryQuery69(context)

    private val filter = AzerBrowserDownloadHistoryFilter69()

    private val sorter = AzerBrowserDownloadHistorySorter69()

    fun refresh(): List<AzerBrowserDownloadHistoryItem69> {
        return query.getAll()
    }

    fun completed(): List<AzerBrowserDownloadHistoryItem69> {
        return filter.completed(refresh())
    }

    fun running(): List<AzerBrowserDownloadHistoryItem69> {
        return filter.running(refresh())
    }

    fun failed(): List<AzerBrowserDownloadHistoryItem69> {
        return filter.failed(refresh())
    }

    fun search(name: String): List<AzerBrowserDownloadHistoryItem69> {
        return filter.byName(refresh(), name)
    }

    fun newest(): List<AzerBrowserDownloadHistoryItem69> {
        return sorter.newest(refresh())
    }

    fun largest(): List<AzerBrowserDownloadHistoryItem69> {
        return sorter.largest(refresh())
    }

    fun alphabetical(): List<AzerBrowserDownloadHistoryItem69> {
        return sorter.alphabetical(refresh())
    }
}
