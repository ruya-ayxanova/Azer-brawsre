
package com.azer.browser

object AzerBrowserDownloadHistorySummaryFactory97 {

    fun create(
        items: List<AzerBrowserDownloadUiItem96>
    ): AzerBrowserDownloadHistorySummary97 {
        return AzerBrowserDownloadHistorySummary97(
            total = items.size,
            active = items.count {
                it.status.name == "RUNNING" ||
                it.status.name == "QUEUED" ||
                it.status.name == "PAUSED"
            },
            completed = items.count {
                it.status.name == "COMPLETED"
            },
            failed = items.count {
                it.status.name == "FAILED" ||
                it.status.name == "INTERRUPTED"
            },
            cancelled = items.count {
                it.status.name == "CANCELLED"
            }
        )
    }
}
