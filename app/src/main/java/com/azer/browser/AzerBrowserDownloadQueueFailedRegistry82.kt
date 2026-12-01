package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadQueueFailedRegistry82 {

    private val failed =
        ConcurrentHashMap<String, String>()

    fun add(id: String, message: String) {
        failed[id] = message
    }

    fun get(id: String): String? {
        return failed[id]
    }

    fun remove(id: String) {
        failed.remove(id)
    }

    fun ids(): List<String> {
        return failed.keys.toList()
    }

    fun clear() {
        failed.clear()
    }
}
