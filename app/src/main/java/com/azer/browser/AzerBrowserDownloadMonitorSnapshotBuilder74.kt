package com.azer.browser

object AzerBrowserDownloadMonitorSnapshotBuilder74 {

    fun build(
        records: List<AzerBrowserDownloadRecord73>
    ): AzerBrowserDownloadMonitorSnapshot74 {

        return AzerBrowserDownloadMonitorSnapshot74(
            records = records.toList(),
            progressItems =
                AzerBrowserDownloadProgressMapper74.mapAll(records),
            activeCount = records.count {
                it.status == AzerBrowserDownloadRecordStatus73.RUNNING ||
                    it.status == AzerBrowserDownloadRecordStatus73.PENDING
            },
            completedCount = records.count {
                it.status == AzerBrowserDownloadRecordStatus73.COMPLETED
            },
            failedCount = records.count {
                it.status == AzerBrowserDownloadRecordStatus73.FAILED
            }
        )
    }
}
