package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadIntegrationEventBus84 {

    private val listeners =
        CopyOnWriteArrayList<AzerBrowserDownloadIntegrationListener84>()

    fun subscribe(listener: AzerBrowserDownloadIntegrationListener84) {
        if (!listeners.contains(listener)) {
            listeners.add(listener)
        }
    }

    fun unsubscribe(listener: AzerBrowserDownloadIntegrationListener84) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserDownloadIntegrationEvent84) {
        listeners.forEach { listener ->
            try {
                listener.onEvent(event)
            } catch (_: Exception) {
            }
        }
    }

    fun listenerCount(): Int {
        return listeners.size
    }

    fun clear() {
        listeners.clear()
    }
}
