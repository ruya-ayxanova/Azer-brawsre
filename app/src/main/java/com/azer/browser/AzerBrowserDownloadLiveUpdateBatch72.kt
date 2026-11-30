package com.azer.browser

data class AzerBrowserDownloadLiveUpdateBatch72(
    val changedIds: Set<Long> = emptySet(),
    val removedIds: Set<Long> = emptySet(),
    val fullRefresh: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
) {

    fun isEmpty(): Boolean {
        return changedIds.isEmpty() &&
                removedIds.isEmpty() &&
                !fullRefresh
    }

    fun merge(
        other: AzerBrowserDownloadLiveUpdateBatch72
    ): AzerBrowserDownloadLiveUpdateBatch72 {

        return AzerBrowserDownloadLiveUpdateBatch72(
            changedIds = changedIds + other.changedIds,
            removedIds = removedIds + other.removedIds,
            fullRefresh = fullRefresh || other.fullRefresh,
            timestamp = maxOf(timestamp, other.timestamp)
        )
    }
}
