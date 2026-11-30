package com.azer.browser

import android.content.Context
import android.view.View
import android.widget.LinearLayout

class AzerBrowserDownloadUiScreenController71(
    private val context: Context
) {

    private val uiManager =
        AzerBrowserDownloadUiManager70(context)

    private val searchController =
        AzerBrowserDownloadUiSearchController71()

    private var currentFilter =
        AzerBrowserDownloadUiFilter70.ALL

    private var latestItems =
        emptyList<AzerBrowserDownloadUiItem70>()

    fun createScreen(
        onOpen: (Long) -> Unit,
        onDelete: (Long) -> Unit
    ): View {

        val snapshot = uiManager.refresh()

        latestItems = snapshot.state.items

        val filtered = searchController.filter(latestItems)

        return AzerBrowserDownloadUiScreen71(context).create(
            items = filtered,
            statistics = snapshot.statistics,
            onSearch = { query ->
                searchController.setQuery(query)
            },
            onFilter = { filter ->
                currentFilter = filter
                uiManager.setFilter(filter)
            },
            onRefresh = {
                uiManager.refresh()
            },
            onDeleteCompleted = {
                uiManager.deleteCompleted()
            },
            onOpen = onOpen,
            onDelete = onDelete
        )
    }

    fun refresh(): AzerBrowserDownloadUiSnapshot70 {
        val snapshot = uiManager.refresh()
        latestItems = snapshot.state.items
        return snapshot
    }

    fun currentItems(): List<AzerBrowserDownloadUiItem70> {
        return searchController.filter(latestItems)
    }

    fun currentFilter(): AzerBrowserDownloadUiFilter70 {
        return currentFilter
    }

    fun delete(id: Long): Boolean {
        val deleted = uiManager.delete(id)
        if (deleted) refresh()
        return deleted
    }

    fun open(id: Long): Boolean {
        return uiManager.open(id)
    }
}
