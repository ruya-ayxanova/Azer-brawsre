package com.azer.browser

class AzerBrowserNavigationEventBus58 {

    private val listeners =
        mutableListOf<(AzerBrowserNavigationEvent58) -> Unit>()

    fun subscribe(listener: (AzerBrowserNavigationEvent58) -> Unit) {
        listeners.add(listener)
    }

    fun unsubscribe(listener: (AzerBrowserNavigationEvent58) -> Unit) {
        listeners.remove(listener)
    }

    fun publish(event: AzerBrowserNavigationEvent58) {
        listeners.toList().forEach { it(event) }
    }

    fun clear() {
        listeners.clear()
    }
}
