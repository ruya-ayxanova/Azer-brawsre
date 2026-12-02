package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadBackendEventBus90 {

    private val listeners =
        CopyOnWriteArrayList<AzerBrowserDownloadBackendListener90>()

    fun subscribe(listener: AzerBrowserDownloadBackendListener90) {
        listeners.addIfAbsent(listener)
    }

    fun unsubscribe(listener: AzerBrowserDownloadBackendListener90) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserDownloadBackendEvent90) {
        listeners.forEach { listener ->
            try {
                listener.onEvent(event)
            } catch (_: Exception) {
                // Dinleyici hatası backend akışını durdurmaz.
            }
        }
    }

    fun clear() {
        listeners.clear()
    }
}
