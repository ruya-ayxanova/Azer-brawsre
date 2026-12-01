package com.azer.browser

class AzerBrowserDownloadQueueSnapshotFactory82(
    private val waiting: AzerBrowserDownloadQueueStore82,
    private val active: AzerBrowserDownloadQueueActiveRegistry82,
    private val completed: AzerBrowserDownloadQueueCompletedRegistry82,
    private val failed: AzerBrowserDownloadQueueFailedRegistry82,
    private val cancelledIds: MutableSet<String>
) {

    fun create(): AzerBrowserDownloadQueueSnapshot82 {
        return AzerBrowserDownloadQueueSnapshot82(
            waiting = waiting.all(),
            activeIds = active.all().map { it.id },
            completedIds = completed.ids(),
            failedIds = failed.ids(),
            cancelledIds = cancelledIds.toList()
        )
    }
}
