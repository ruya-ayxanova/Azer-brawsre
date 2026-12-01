package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadFlowEventBus88 {

    private val listeners =
        CopyOnWriteArrayList<AzerBrowserDownloadFlowListener88>()

    fun subscribe(
        listener: AzerBrowserDownloadFlowListener88
    ) {
        listeners.addIfAbsent(listener)
    }

    fun unsubscribe(
        listener: AzerBrowserDownloadFlowListener88
    ) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserDownloadFlowEvent88) {
        listeners.forEach { listener ->
            try {
                listener.onEvent(event)
            } catch (_: Exception) {
                // Bir dinleyicinin hatası diğerlerini durdurmaz.
            }
        }
    }

    fun clear() {
        listeners.clear()
    }
}
