package com.azer.browser

object AzerBrowserDownloadRecordStatisticsBuilder73 {

    fun build(
        records: List<AzerBrowserDownloadRecord73>
    ): AzerBrowserDownloadRecordStatistics73 {

        return AzerBrowserDownloadRecordStatistics73(
            total = records.size,
            pending = records.count {
                it.status == AzerBrowserDownloadRecordStatus73.PENDING
            },
            running = records.count {
                it.status == AzerBrowserDownloadRecordStatus73.RUNNING
            },
            paused = records.count {
                it.status == AzerBrowserDownloadRecordStatus73.PAUSED
            },
            completed = records.count {
                it.status == AzerBrowserDownloadRecordStatus73.COMPLETED
            },
            failed = records.count {
                it.status == AzerBrowserDownloadRecordStatus73.FAILED
            },
            downloadedBytes = records.sumOf {
                it.downloadedBytes.coerceAtLeast(0L)
            }
        )
    }
}
