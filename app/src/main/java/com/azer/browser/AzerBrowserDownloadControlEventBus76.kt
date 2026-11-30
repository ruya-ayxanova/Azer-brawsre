package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadControlEventBus76 {

    private val listeners =
        CopyOnWriteArrayList<AzerBrowserDownloadControlListener76>()

    fun subscribe(
        listener: AzerBrowserDownloadControlListener76
    ) {
        listeners.addIfAbsent(listener)
    }

    fun unsubscribe(
        listener: AzerBrowserDownloadControlListener76
    ) {
        listeners.remove(listener)
    }

    fun publish(
        event: AzerBrowserDownloadControlEvent76
    ) {
        listeners.forEach { listener ->
            try {
                listener.onControlEvent(event)
            } catch (_: Exception) {
                // Bir dinleyici hata verse bile diğerleri çalışır.
            }
        }
    }

    fun clear() {
        listeners.clear()
    }
}
