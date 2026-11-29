package com.azer.browser

class AzerBrowserTabNavigationEventBus62 {

    private val listeners = mutableListOf<
        (AzerBrowserTabNavigationEvent62) -> Unit
    >()

    fun subscribe(
        listener: (AzerBrowserTabNavigationEvent62) -> Unit
    ) {
        if (!listeners.contains(listener)) {
            listeners.add(listener)
        }
    }

    fun unsubscribe(
        listener: (AzerBrowserTabNavigationEvent62) -> Unit
    ) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserTabNavigationEvent62) {
        listeners.toList().forEach { it(event) }
    }

    fun clear() {
        listeners.clear()
    }
}
