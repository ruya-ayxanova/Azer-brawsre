package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadCallbackRegistry93 {

    private val callbacks =
        ConcurrentHashMap<String, AzerBrowserDownloadEngineBindingCallback89>()

    fun register(
        id: String,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): Boolean {
        if (id.isBlank()) return false
        return callbacks.putIfAbsent(id, callback) == null
    }

    fun get(
        id: String
    ): AzerBrowserDownloadEngineBindingCallback89? {
        return callbacks[id]
    }

    fun remove(
        id: String
    ): AzerBrowserDownloadEngineBindingCallback89? {
        return callbacks.remove(id)
    }

    fun contains(id: String): Boolean {
        return callbacks.containsKey(id)
    }

    fun size(): Int {
        return callbacks.size
    }

    fun clear() {
        callbacks.clear()
    }
}
