package com.azer.browser

class AzerBrowserTabEventBus55 {

    private val listeners =
        mutableListOf<(AzerBrowserTabEvent55) -> Unit>()

    fun subscribe(listener: (AzerBrowserTabEvent55) -> Unit) {
        if (!listeners.contains(listener)) {
            listeners.add(listener)
        }
    }

    fun unsubscribe(listener: (AzerBrowserTabEvent55) -> Unit) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserTabEvent55) {
        listeners.toList().forEach { it(event) }
    }

    fun clear() {
        listeners.clear()
    }
}
