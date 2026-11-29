package com.azer.browser

class AzerBrowserTabLifecycleEventBus60 {

    private val listeners =
        mutableListOf<(AzerBrowserTabLifecycleEvent60) -> Unit>()

    fun subscribe(listener: (AzerBrowserTabLifecycleEvent60) -> Unit) {
        listeners.add(listener)
    }

    fun unsubscribe(listener: (AzerBrowserTabLifecycleEvent60) -> Unit) {
        listeners.remove(listener)
    }

    fun publish(event: AzerBrowserTabLifecycleEvent60) {
        listeners.toList().forEach { it(event) }
    }

    fun clear() {
        listeners.clear()
    }
}
