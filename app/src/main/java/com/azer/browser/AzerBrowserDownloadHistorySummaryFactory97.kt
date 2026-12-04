package com.azer.browser

object AzerBrowserDownloadHistorySummaryFactory97 {

    fun create(
        items: List<AzerBrowserDownloadUiItem96>
    ): AzerBrowserDownloadHistorySummary97 {
        return AzerBrowserDownloadHistorySummary97(
            total = items.size,
            active = items.count {
                it.status == "RUNNING" ||
                it.status == "QUEUED" ||
                it.status == "PAUSED"
            },
            completed = items.count {
                it.status == "COMPLETED"
            },
            failed = items.count {
                it.status == "FAILED" ||
                it.status == "INTERRUPTED"
            },
            cancelled = items.count {
                it.status == "CANCELLED"
            }
        )
    }
}
