package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserUnifiedDownloadEventBus80 {

    private val listeners =
        CopyOnWriteArrayList<AzerBrowserUnifiedDownloadListener80>()

    fun subscribe(listener: AzerBrowserUnifiedDownloadListener80) {
        listeners.addIfAbsent(listener)
    }

    fun unsubscribe(listener: AzerBrowserUnifiedDownloadListener80) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserUnifiedDownloadEvent80) {
        listeners.forEach { listener ->
            try {
                listener.onEvent(event)
            } catch (_: Exception) {
            }
        }
    }

    fun listenerCount(): Int = listeners.size

    fun clear() {
        listeners.clear()
    }
}
