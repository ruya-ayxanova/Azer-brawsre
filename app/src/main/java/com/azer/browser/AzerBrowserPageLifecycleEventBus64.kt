package com.azer.browser

class AzerBrowserPageLifecycleEventBus64 {

    private val listeners = mutableListOf<
        (AzerBrowserPageLifecycleEvent64) -> Unit
    >()

    fun subscribe(
        listener: (AzerBrowserPageLifecycleEvent64) -> Unit
    ) {
        if (!listeners.contains(listener)) {
            listeners.add(listener)
        }
    }

    fun unsubscribe(
        listener: (AzerBrowserPageLifecycleEvent64) -> Unit
    ) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserPageLifecycleEvent64) {
        listeners.toList().forEach { it(event) }
    }

    fun clear() {
        listeners.clear()
    }
}
