package com.azer.browser

class AzerBrowserDownloadQueueRuntimeMonitor87(
    private val store: AzerBrowserDownloadIntegrationStore84
) {

    fun snapshot(): AzerBrowserDownloadQueueRuntimeSnapshot87 {
        val items = store.all()

        return AzerBrowserDownloadQueueRuntimeSnapshot87(
            waitingCount = items.count {
                it.status == AzerBrowserDownloadIntegrationStatus84.WAITING
            },
            runningCount = items.count {
                it.status == AzerBrowserDownloadIntegrationStatus84.RUNNING
            },
            completedCount = items.count {
                it.status == AzerBrowserDownloadIntegrationStatus84.COMPLETED
            },
            failedCount = items.count {
                it.status == AzerBrowserDownloadIntegrationStatus84.FAILED
            },
            cancelledCount = items.count {
                it.status == AzerBrowserDownloadIntegrationStatus84.CANCELLED
            },
            totalCount = items.size
        )
    }
}
