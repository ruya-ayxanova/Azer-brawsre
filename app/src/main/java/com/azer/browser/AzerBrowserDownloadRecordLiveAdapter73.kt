package com.azer.browser

class AzerBrowserDownloadRecordLiveAdapter73(
    private val liveUi: AzerBrowserDownloadLiveFacade72
) {

    fun publish(
        snapshot: AzerBrowserDownloadRecordSnapshot73
    ) {
        liveUi.updateCounts(
            total = snapshot.allRecords.size,
            visible = snapshot.visibleRecords.size
        )

        liveUi.changed(
            changedIds = snapshot.visibleRecords
                .map { it.id }
                .toSet()
        )
    }

    fun publishSearch(query: String) {
        liveUi.search(query)
    }

    fun publishFilter(
        status: AzerBrowserDownloadRecordStatus73?
    ) {
        liveUi.filter(status?.name ?: "ALL")
    }

    fun refreshStarted() {
        liveUi.refreshStarted()
    }

    fun refreshFinished() {
        liveUi.refreshFinished()
    }
}
