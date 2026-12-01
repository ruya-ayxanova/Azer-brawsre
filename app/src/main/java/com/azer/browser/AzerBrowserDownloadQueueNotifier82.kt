package com.azer.browser

class AzerBrowserDownloadQueueNotifier82 {

    private val listeners =
        java.util.concurrent.CopyOnWriteArrayList<
            AzerBrowserDownloadQueueListener82
        >()

    fun subscribe(listener: AzerBrowserDownloadQueueListener82) {
        listeners.addIfAbsent(listener)
    }

    fun unsubscribe(listener: AzerBrowserDownloadQueueListener82) {
        listeners.remove(listener)
    }

    fun notify(event: AzerBrowserDownloadQueueEvent82) {
        listeners.forEach {
            try {
                it.onQueueEvent(event)
            } catch (_: Exception) {
            }
        }
    }

    fun listenerCount(): Int = listeners.size
}
