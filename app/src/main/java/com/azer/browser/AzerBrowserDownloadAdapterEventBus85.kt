package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadAdapterEventBus85 {

    private val listeners =
        CopyOnWriteArrayList<(AzerBrowserDownloadAdapterEvent85) -> Unit>()

    fun subscribe(
        listener: (AzerBrowserDownloadAdapterEvent85) -> Unit
    ) {
        if (!listeners.contains(listener)) {
            listeners.add(listener)
        }
    }

    fun unsubscribe(
        listener: (AzerBrowserDownloadAdapterEvent85) -> Unit
    ) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserDownloadAdapterEvent85) {
        listeners.forEach { listener ->
            try {
                listener(event)
            } catch (_: Exception) {
            }
        }
    }

    fun clear() {
        listeners.clear()
    }

    fun listenerCount(): Int = listeners.size
}
