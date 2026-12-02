package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadRuntimeRegistry92 {

    private val activeIds = ConcurrentHashMap.newKeySet<String>()

    fun register(id: String): Boolean {
        if (id.isBlank()) return false
        return activeIds.add(id)
    }

    fun contains(id: String): Boolean {
        return activeIds.contains(id)
    }

    fun remove(id: String): Boolean {
        return activeIds.remove(id)
    }

    fun activeCount(): Int {
        return activeIds.size
    }

    fun all(): List<String> {
        return activeIds.toList()
    }

    fun clear() {
        activeIds.clear()
    }
}
