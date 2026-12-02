
package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadBackendRuntimeEventBus91 {

    private val listeners =
        CopyOnWriteArrayList<AzerBrowserDownloadBackendRuntimeListener91>()

    fun subscribe(listener: AzerBrowserDownloadBackendRuntimeListener91) {
        listeners.addIfAbsent(listener)
    }

    fun unsubscribe(listener: AzerBrowserDownloadBackendRuntimeListener91) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserDownloadBackendRuntimeEvent91) {
        listeners.forEach {
            try {
                it.onEvent(event)
            } catch (_: Exception) {
            }
        }
    }

    fun listenerCount(): Int = listeners.size
}
