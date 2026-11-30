package com.azer.browser

import android.content.Context

class AzerBrowserDownloadUiManager70(
    context: Context
) {

    private val controller =
        AzerBrowserDownloadUiController70(context)

    private val presenter =
        AzerBrowserDownloadUiPresenter70()

    private var lastSnapshot =
        controller.refresh()

    fun refresh(): AzerBrowserDownloadUiSnapshot70 {
        lastSnapshot = controller.refresh()
        return lastSnapshot
    }

    fun setFilter(
        filter: AzerBrowserDownloadUiFilter70
    ): AzerBrowserDownloadUiSnapshot70 {
        lastSnapshot = controller.setFilter(filter)
        return lastSnapshot
    }

    fun search(
        query: String
    ): List<AzerBrowserDownloadUiItem70> {
        return presenter.search(
            lastSnapshot.state.items,
            query
        )
    }

    fun sortNewest() =
        presenter.newest(lastSnapshot.state.items)

    fun sortAlphabetically() =
        presenter.alphabetical(lastSnapshot.state.items)

    fun sortLargest() =
        presenter.largest(lastSnapshot.state.items)

    fun sortCompletedFirst() =
        presenter.completedFirst(lastSnapshot.state.items)

    fun open(id: Long): Boolean =
        controller.open(id)

    fun delete(id: Long): Boolean {
        val result = controller.delete(id)
        if (result) refresh()
        return result
    }

    fun deleteCompleted(): Int {
        val result = controller.deleteAllCompleted()
        refresh()
        return result
    }

    fun snapshot(): AzerBrowserDownloadUiSnapshot70 =
        lastSnapshot
}
