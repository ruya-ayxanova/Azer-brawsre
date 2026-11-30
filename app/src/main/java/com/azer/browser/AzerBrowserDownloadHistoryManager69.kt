package com.azer.browser

import android.content.Context

class AzerBrowserDownloadHistoryManager69(
    context: Context
) {

    private val controller =
        AzerBrowserDownloadHistoryController69(context)

    private val actions =
        AzerBrowserDownloadHistoryActions69(context)

    private val statsCalculator =
        AzerBrowserDownloadHistoryStatsCalculator69()

    fun all() = controller.refresh()

    fun completed() = controller.completed()

    fun running() = controller.running()

    fun failed() = controller.failed()

    fun search(query: String) = controller.search(query)

    fun newest() = controller.newest()

    fun largest() = controller.largest()

    fun alphabetical() = controller.alphabetical()

    fun statistics() = statsCalculator.calculate(all())

    fun open(id: Long) = actions.open(id)

    fun delete(id: Long) = actions.delete(id)

    fun exists(id: Long) = actions.isFileAvailable(id)
}
