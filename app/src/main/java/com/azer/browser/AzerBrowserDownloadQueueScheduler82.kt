package com.azer.browser

class AzerBrowserDownloadQueueScheduler82(
    private val config: AzerBrowserDownloadQueueConfig82,
    private val waiting: AzerBrowserDownloadQueueStore82,
    private val active: AzerBrowserDownloadQueueActiveRegistry82
) {

    fun canStart(): Boolean {
        return active.size() < config.maxConcurrent.coerceAtLeast(1)
    }

    fun next(): AzerBrowserDownloadQueueItem82? {
        if (!canStart()) return null

        return waiting.all().firstOrNull { !active.contains(it.id) }
    }

    fun activeCount(): Int = active.size()

    fun waitingCount(): Int = waiting.size()

    fun maxConcurrent(): Int = config.maxConcurrent.coerceAtLeast(1)
}
