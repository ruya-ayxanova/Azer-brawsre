package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadQueueStore82 {

    private val items =
        ConcurrentHashMap<String, AzerBrowserDownloadQueueItem82>()

    fun put(item: AzerBrowserDownloadQueueItem82) {
        items[item.id] = item
    }

    fun get(id: String): AzerBrowserDownloadQueueItem82? {
        return items[id]
    }

    fun remove(id: String): AzerBrowserDownloadQueueItem82? {
        return items.remove(id)
    }

    fun all(): List<AzerBrowserDownloadQueueItem82> {
        return items.values.sortedWith(
            compareByDescending<AzerBrowserDownloadQueueItem82> { it.priority }
                .thenBy { it.addedAt }
        )
    }

    fun contains(id: String): Boolean = items.containsKey(id)

    fun size(): Int = items.size

    fun clear() {
        items.clear()
    }
}
