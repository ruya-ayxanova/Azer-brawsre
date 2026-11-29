package com.azer.browser

class AzerBrowserTabNavigationEventBus59 {

    private val listeners =
        mutableListOf<(AzerBrowserTabNavigationEvent59) -> Unit>()

    fun subscribe(listener: (AzerBrowserTabNavigationEvent59) -> Unit) {
        listeners.add(listener)
    }

    fun unsubscribe(listener: (AzerBrowserTabNavigationEvent59) -> Unit) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserTabNavigationEvent59) {
        listeners.toList().forEach { it(event) }
    }

    fun clear() {
        listeners.clear()
    }
}
