
package com.azer.browser

class AzerBrowserDownloadEventBus67 {

    private val listeners =
        mutableSetOf<(AzerBrowserDownloadEvent67) -> Unit>()

    fun subscribe(
        listener: (AzerBrowserDownloadEvent67) -> Unit
    ) {
        listeners.add(listener)
    }

    fun unsubscribe(
        listener: (AzerBrowserDownloadEvent67) -> Unit
    ) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserDownloadEvent67) {
        listeners.toList().forEach { listener ->
            try {
                listener(event)
            } catch (_: Exception) {
            }
        }
    }

    fun clear() {
        listeners.clear()
    }
}
