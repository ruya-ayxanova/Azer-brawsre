package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadBackendRegistry90 {

    private val active =
        ConcurrentHashMap.newKeySet<String>()

    fun register(id: String): Boolean {
        return active.add(id)
    }

    fun unregister(id: String): Boolean {
        return active.remove(id)
    }

    fun contains(id: String): Boolean {
        return active.contains(id)
    }

    fun count(): Int {
        return active.size
    }

    fun ids(): Set<String> {
        return active.toSet()
    }

    fun clear() {
        active.clear()
    }
}
