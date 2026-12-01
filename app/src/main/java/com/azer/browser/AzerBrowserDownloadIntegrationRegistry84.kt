package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadIntegrationRegistry84 {

    private val active = ConcurrentHashMap<String, Boolean>()

    fun register(id: String): Boolean {
        return active.putIfAbsent(id, true) == null
    }

    fun unregister(id: String): Boolean {
        return active.remove(id) != null
    }

    fun contains(id: String): Boolean {
        return active.containsKey(id)
    }

    fun count(): Int {
        return active.size
    }

    fun ids(): Set<String> {
        return active.keys.toSet()
    }

    fun clear() {
        active.clear()
    }
}
