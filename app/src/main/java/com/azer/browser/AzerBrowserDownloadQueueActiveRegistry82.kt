package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadQueueActiveRegistry82 {

    private val active =
        ConcurrentHashMap<String, AzerBrowserDownloadQueueItem82>()

    fun add(item: AzerBrowserDownloadQueueItem82): Boolean {
        return active.putIfAbsent(item.id, item) == null
    }

    fun remove(id: String): AzerBrowserDownloadQueueItem82? {
        return active.remove(id)
    }

    fun get(id: String): AzerBrowserDownloadQueueItem82? {
        return active[id]
    }

    fun all(): List<AzerBrowserDownloadQueueItem82> {
        return active.values.toList()
    }

    fun contains(id: String): Boolean {
        return active.containsKey(id)
    }

    fun size(): Int = active.size
}
