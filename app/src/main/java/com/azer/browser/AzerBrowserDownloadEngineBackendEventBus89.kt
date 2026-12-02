package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadEngineBackendEventBus89 {

    private val listeners =
        CopyOnWriteArrayList<AzerBrowserDownloadEngineBackendListener89>()

    fun subscribe(listener: AzerBrowserDownloadEngineBackendListener89) {
        listeners.addIfAbsent(listener)
    }

    fun unsubscribe(listener: AzerBrowserDownloadEngineBackendListener89) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserDownloadEngineBackendEvent89) {
        listeners.forEach { listener ->
            try {
                listener.onBackendEvent(event)
            } catch (_: Exception) {
                // Diğer dinleyiciler çalışmaya devam eder.
            }
        }
    }

    fun clear() {
        listeners.clear()
    }
}
