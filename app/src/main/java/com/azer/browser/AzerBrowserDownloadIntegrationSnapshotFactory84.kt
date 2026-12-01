package com.azer.browser

class AzerBrowserDownloadIntegrationSnapshotFactory84(
    private val store: AzerBrowserDownloadIntegrationStore84
) {

    fun create(): AzerBrowserDownloadIntegrationSnapshot84 {
        val items = store.all()

        return AzerBrowserDownloadIntegrationSnapshot84(
            waiting = items.filter {
                it.status == AzerBrowserDownloadIntegrationStatus84.WAITING
            },
            running = items.filter {
                it.status == AzerBrowserDownloadIntegrationStatus84.RUNNING
            },
            completed = items.filter {
                it.status == AzerBrowserDownloadIntegrationStatus84.COMPLETED
            },
            failed = items.filter {
                it.status == AzerBrowserDownloadIntegrationStatus84.FAILED
            },
            cancelled = items.filter {
                it.status == AzerBrowserDownloadIntegrationStatus84.CANCELLED
            }
        )
    }
}
