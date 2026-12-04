package com.azer.browser

object AzerBrowserDownloadHistorySummaryFactory97 {

    fun create(
        items: List<AzerBrowserDownloadUiItem96>
    ): AzerBrowserDownloadHistorySummary97 {
        return AzerBrowserDownloadHistorySummary97(
            total = items.size,
            active = items.count {
                val s = it.status.toString()
                s == "RUNNING" || s == "QUEUED" || s == "PAUSED"
            },
            completed = items.count {
                it.status.toString() == "COMPLETED"
            },
            failed = items.count {
                val s = it.status.toString()
                s == "FAILED" || s == "INTERRUPTED"
            },
            cancelled = items.count {
                it.status.toString() == "CANCELLED"
            }
        )
    }
}
