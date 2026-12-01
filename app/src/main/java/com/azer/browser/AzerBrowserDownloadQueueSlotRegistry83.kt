package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadQueueSlotRegistry83 {

    private val slots =
        ConcurrentHashMap<String, AzerBrowserDownloadQueueSlot83>()

    fun acquire(id: String): Boolean {
        return slots.putIfAbsent(
            id,
            AzerBrowserDownloadQueueSlot83(id)
        ) == null
    }

    fun release(id: String): Boolean {
        return slots.remove(id) != null
    }

    fun contains(id: String): Boolean {
        return slots.containsKey(id)
    }

    fun count(): Int = slots.size

    fun ids(): List<String> = slots.keys.toList()

    fun clear() {
        slots.clear()
    }
}
