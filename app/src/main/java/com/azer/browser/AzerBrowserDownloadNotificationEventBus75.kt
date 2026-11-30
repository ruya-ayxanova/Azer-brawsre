package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadNotificationEventBus75 {

    private val listeners =
        CopyOnWriteArrayList<AzerBrowserDownloadNotificationListener75>()

    fun register(
        listener: AzerBrowserDownloadNotificationListener75
    ) {
        listeners.addIfAbsent(listener)
    }

    fun unregister(
        listener: AzerBrowserDownloadNotificationListener75
    ) {
        listeners.remove(listener)
    }

    fun publish(
        event: AzerBrowserDownloadNotificationEvent75
    ) {
        listeners.forEach { listener ->
            runCatching {
                listener.onNotificationEvent(event)
            }
        }
    }

    fun clear() {
        listeners.clear()
    }
}
