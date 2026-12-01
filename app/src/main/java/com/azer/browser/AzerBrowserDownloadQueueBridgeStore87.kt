package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadQueueBridgeStore87 {

    private val items =
        ConcurrentHashMap<String, AzerBrowserDownloadQueueBridgeItem87>()

    fun put(item: AzerBrowserDownloadQueueBridgeItem87) {
        items[item.id] = item
    }

    fun get(id: String): AzerBrowserDownloadQueueBridgeItem87? {
        return items[id]
    }

    fun remove(id: String): AzerBrowserDownloadQueueBridgeItem87? {
        return items.remove(id)
    }

    fun all(): List<AzerBrowserDownloadQueueBridgeItem87> {
        return items.values.toList()
    }

    fun contains(id: String): Boolean {
        return items.containsKey(id)
    }

    fun size(): Int = items.size
}
