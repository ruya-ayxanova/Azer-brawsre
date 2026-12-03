package com.azer.browser

object AzerBrowserDownloadHistorySummaryFactory97 {

    fun create(
        items: List<AzerBrowserDownloadUiItem96>
    ): AzerBrowserDownloadHistorySummary97 {
        return AzerBrowserDownloadHistorySummary97(
            total = items.size,
            active = items.count {
                it.status == AzerBrowserDownloadUiStatus70.DOWNLOADING ||
                it.status == AzerBrowserDownloadUiStatus70.WAITING ||
                it.status == AzerBrowserDownloadUiStatus70.PAUSED
            },
            completed = items.count {
                it.status == AzerBrowserDownloadUiStatus70.COMPLETED
            },
            failed = items.count {
                it.status == AzerBrowserDownloadUiStatus70.FAILED
            },
            cancelled = 0
        )
    }
}
