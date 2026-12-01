package com.azer.browser

class AzerBrowserDownloadFlowScheduler88(
    private val config: AzerBrowserDownloadFlowConfig88,
    private val queue: AzerBrowserDownloadFlowQueue88,
    private val registry: AzerBrowserDownloadFlowRegistry88
) {

    @Synchronized
    fun reserveNext(): String? {
        if (registry.count() >= config.maxConcurrentDownloads) {
            return null
        }

        while (true) {
            val id = queue.next() ?: return null

            if (registry.register(id)) {
                return id
            }
        }
    }

    fun release(id: String): Boolean {
        return registry.unregister(id)
    }

    fun activeCount(): Int {
        return registry.count()
    }

    fun waitingCount(): Int {
        return queue.size()
    }
}
