package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadQueueBridgeEventBus87 {

    private val listeners =
        CopyOnWriteArrayList<AzerBrowserDownloadQueueBridgeListener87>()

    fun subscribe(listener: AzerBrowserDownloadQueueBridgeListener87) {
        if (!listeners.contains(listener)) {
            listeners.add(listener)
        }
    }

    fun unsubscribe(listener: AzerBrowserDownloadQueueBridgeListener87) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserDownloadQueueBridgeEvent87) {
        listeners.forEach {
            try {
                it.onEvent(event)
            } catch (_: Exception) {
            }
        }
    }

    fun clear() {
        listeners.clear()
    }
}
