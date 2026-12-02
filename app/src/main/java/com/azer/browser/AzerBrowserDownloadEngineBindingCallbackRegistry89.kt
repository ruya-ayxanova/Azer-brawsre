package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadEngineBindingCallbackRegistry89 {

    private val callbacks =
        ConcurrentHashMap<String, AzerBrowserDownloadEngineBindingCallback89>()

    fun register(
        id: String,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): Boolean {
        return callbacks.putIfAbsent(id, callback) == null
    }

    fun get(id: String): AzerBrowserDownloadEngineBindingCallback89? {
        return callbacks[id]
    }

    fun remove(id: String): AzerBrowserDownloadEngineBindingCallback89? {
        return callbacks.remove(id)
    }

    fun count(): Int {
        return callbacks.size
    }

    fun clear() {
        callbacks.clear()
    }
}
