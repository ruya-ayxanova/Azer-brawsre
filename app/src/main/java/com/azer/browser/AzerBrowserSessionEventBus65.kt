
package com.azer.browser

class AzerBrowserSessionEventBus65 {

    private val listeners =
        mutableSetOf<(AzerBrowserSessionEvent65) -> Unit>()

    fun subscribe(
        listener: (AzerBrowserSessionEvent65) -> Unit
    ) {
        listeners.add(listener)
    }

    fun unsubscribe(
        listener: (AzerBrowserSessionEvent65) -> Unit
    ) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserSessionEvent65) {
        listeners.toList().forEach { listener ->
            try {
                listener(event)
            } catch (_: Exception) {
            }
        }
    }

    fun clearListeners() {
        listeners.clear()
    }
}
