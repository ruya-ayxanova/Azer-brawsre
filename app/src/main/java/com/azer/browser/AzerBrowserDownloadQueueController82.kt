package com.azer.browser

class AzerBrowserDownloadQueueController82(
    private val enqueuer: AzerBrowserDownloadQueueEnqueuer82,
    private val runner: AzerBrowserDownloadQueueRunner82,
    private val cancelHandler: AzerBrowserDownloadQueueCancelHandler82,
    private val snapshotFactory: AzerBrowserDownloadQueueSnapshotFactory82,
    private val config: AzerBrowserDownloadQueueConfig82
) {

    fun add(
        request: AzerBrowserUnifiedDownloadRequest80,
        priority: Int = 0
    ): String? {

        val error =
            AzerBrowserUnifiedDownloadValidator80.validate(request)

        if (error != null) return null

        val item = AzerBrowserDownloadQueueItem82(
            id = AzerBrowserUnifiedDownloadId80.create(),
            request = request,
            priority = priority
        )

        if (!enqueuer.enqueue(item)) return null

        if (config.autoStart) {
            runner.resumeScheduling()
        }

        return item.id
    }

    fun cancel(id: String): Boolean {
        return cancelHandler.cancel(id)
    }

    fun pauseQueue() {
        runner.stopScheduling()
    }

    fun resumeQueue() {
        runner.resumeScheduling()
    }

    fun snapshot(): AzerBrowserDownloadQueueSnapshot82 {
        return snapshotFactory.create()
    }

    fun isAutoStartEnabled(): Boolean = config.autoStart
}
