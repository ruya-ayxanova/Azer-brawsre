package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadQueueCompletionGuard83 {

    private val handled = ConcurrentHashMap<String, Boolean>()

    fun mark(id: String): Boolean {
        return handled.putIfAbsent(id, true) == null
    }

    fun isHandled(id: String): Boolean {
        return handled.containsKey(id)
    }

    fun release(id: String) {
        handled.remove(id)
    }

    fun clear() {
        handled.clear()
    }
}
