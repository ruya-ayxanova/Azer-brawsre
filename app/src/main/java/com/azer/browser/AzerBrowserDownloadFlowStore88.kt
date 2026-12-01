package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadFlowStore88 {

    private val items =
        ConcurrentHashMap<String, AzerBrowserDownloadFlowItem88>()

    fun put(item: AzerBrowserDownloadFlowItem88) {
        items[item.request.id] = item
    }

    fun get(id: String): AzerBrowserDownloadFlowItem88? {
        return items[id]
    }

    fun update(
        id: String,
        transform: (AzerBrowserDownloadFlowItem88) ->
            AzerBrowserDownloadFlowItem88
    ): AzerBrowserDownloadFlowItem88? {
        return items.computeIfPresent(id) { _, old ->
            transform(old)
        }
    }

    fun all(): List<AzerBrowserDownloadFlowItem88> {
        return items.values.sortedBy { it.request.id }
    }

    fun remove(id: String): AzerBrowserDownloadFlowItem88? {
        return items.remove(id)
    }

    fun clear() {
        items.clear()
    }
}
