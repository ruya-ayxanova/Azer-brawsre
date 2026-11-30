
package com.azer.browser

object AzerBrowserDownloadStatisticsCalculator67 {

    fun calculate(
        items: List<AzerBrowserDownloadItem67>
    ): AzerBrowserDownloadStatistics67 {

        return AzerBrowserDownloadStatistics67(
            total = items.size,
            active = items.count {
                it.status == AzerBrowserDownloadStatus67.DOWNLOADING ||
                        it.status == AzerBrowserDownloadStatus67.QUEUED
            },
            completed = items.count {
                it.status == AzerBrowserDownloadStatus67.COMPLETED
            },
            failed = items.count {
                it.status == AzerBrowserDownloadStatus67.FAILED
            },
            paused = items.count {
                it.status == AzerBrowserDownloadStatus67.PAUSED
            },
            cancelled = items.count {
                it.status == AzerBrowserDownloadStatus67.CANCELLED
            }
        )
    }
}
