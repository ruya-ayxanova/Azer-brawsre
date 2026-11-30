package com.azer.browser

import android.content.Context

class AzerBrowserDownloadRecordFacade73(
    context: Context,
    liveUi: AzerBrowserDownloadLiveFacade72
) {

    private val controller =
        AzerBrowserDownloadRecordController73(
            AzerBrowserDownloadRecordRepository73(context)
        )

    private val adapter =
        AzerBrowserDownloadRecordLiveAdapter73(liveUi)

    fun refresh(): AzerBrowserDownloadRecordSnapshot73 {
        adapter.refreshStarted()

        return try {
            val result = controller.refresh()
            adapter.publish(result)
            result
        } finally {
            adapter.refreshFinished()
        }
    }

    fun search(
        query: String
    ): AzerBrowserDownloadRecordSnapshot73 {
        adapter.publishSearch(query)

        return controller.setSearch(query).also {
            adapter.publish(it)
        }
    }

    fun filter(
        status: AzerBrowserDownloadRecordStatus73?
    ): AzerBrowserDownloadRecordSnapshot73 {
        adapter.publishFilter(status)

        return controller.setStatus(status).also {
            adapter.publish(it)
        }
    }

    fun sort(
        sort: AzerBrowserDownloadSort73
    ): AzerBrowserDownloadRecordSnapshot73 {
        return controller.setSort(sort).also {
            adapter.publish(it)
        }
    }

    fun current(): AzerBrowserDownloadRecordSnapshot73 {
        return controller.snapshot()
    }
}
