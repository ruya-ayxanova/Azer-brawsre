package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadIntegrationStore84 {

    private val items = ConcurrentHashMap<String, AzerBrowserDownloadIntegrationItem84>()

    fun put(item: AzerBrowserDownloadIntegrationItem84) {
        items[item.id] = item
    }

    fun get(id: String): AzerBrowserDownloadIntegrationItem84? {
        return items[id]
    }

    fun remove(id: String): AzerBrowserDownloadIntegrationItem84? {
        return items.remove(id)
    }

    fun contains(id: String): Boolean {
        return items.containsKey(id)
    }

    fun all(): List<AzerBrowserDownloadIntegrationItem84> {
        return items.values.toList()
    }

    fun clear() {
        items.clear()
    }

    fun size(): Int = items.size
}
