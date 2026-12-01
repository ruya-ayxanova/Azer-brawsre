package com.azer.browser

class AzerBrowserDownloadQueueStarter82(
    private val scheduler: AzerBrowserDownloadQueueScheduler82,
    private val store: AzerBrowserDownloadQueueStore82
) {

    fun next(): AzerBrowserDownloadQueueItem82? {
        return scheduler.next()
    }

    fun removeStarted(id: String) {
        store.remove(id)
    }

    fun hasCapacity(): Boolean {
        return scheduler.canStart()
    }
}
