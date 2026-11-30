package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadMonitorEventBus74 {

    private val listeners =
        CopyOnWriteArrayList<AzerBrowserDownloadMonitorListener74>()

    fun register(listener: AzerBrowserDownloadMonitorListener74) {
        listeners.addIfAbsent(listener)
    }

    fun unregister(listener: AzerBrowserDownloadMonitorListener74) {
        listeners.remove(listener)
    }

    fun publish(event: AzerBrowserDownloadMonitorEvent74) {
        listeners.forEach { listener ->
            runCatching {
                listener.onEvent(event)
            }
        }
    }

    fun clear() {
        listeners.clear()
    }
}
