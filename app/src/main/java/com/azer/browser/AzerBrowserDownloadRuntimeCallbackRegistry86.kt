package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadRuntimeCallbackRegistry86 {

    private val callbacks =
        ConcurrentHashMap<String, AzerBrowserDownloadAdapterCallback85>()

    fun register(
        id: String,
        callback: AzerBrowserDownloadAdapterCallback85
    ): Boolean {
        return callbacks.putIfAbsent(id, callback) == null
    }

    fun get(id: String): AzerBrowserDownloadAdapterCallback85? {
        return callbacks[id]
    }

    fun remove(id: String): AzerBrowserDownloadAdapterCallback85? {
        return callbacks.remove(id)
    }

    fun contains(id: String): Boolean {
        return callbacks.containsKey(id)
    }

    fun allCount(): Int {
        return callbacks.size
    }

    fun clear() {
        callbacks.clear()
    }
}
