package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadQueueCompletedRegistry82 {

    private val completed =
        ConcurrentHashMap<String, Long>()

    fun add(id: String) {
        completed[id] = System.currentTimeMillis()
    }

    fun contains(id: String): Boolean {
        return completed.containsKey(id)
    }

    fun remove(id: String) {
        completed.remove(id)
    }

    fun ids(): List<String> {
        return completed.keys.toList()
    }

    fun clear() {
        completed.clear()
    }
}
