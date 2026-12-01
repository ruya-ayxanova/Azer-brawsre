package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadQueueBridgeRegistry87 {

    private val active =
        ConcurrentHashMap<String, Boolean>()

    fun register(id: String): Boolean {
        return active.putIfAbsent(id, true) == null
    }

    fun unregister(id: String): Boolean {
        return active.remove(id) != null
    }

    fun contains(id: String): Boolean {
        return active.containsKey(id)
    }

    fun count(): Int = active.size

    fun ids(): Set<String> = active.keys.toSet()

    fun clear() {
        active.clear()
    }
}
