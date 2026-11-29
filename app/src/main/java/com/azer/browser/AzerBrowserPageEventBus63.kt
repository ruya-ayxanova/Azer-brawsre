package com.azer.browser

class AzerBrowserPageEventBus63 {

    private val listeners =
        mutableListOf<(AzerBrowserPageEvent63) -> Unit>()

    fun subscribe(listener: (AzerBrowserPageEvent63) -> Unit) {
        if (!listeners.contains(listener)) listeners.add(listener)
    }

    fun unsubscribe(listener: (AzerBrowserPageEvent63) -> Unit) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserPageEvent63) {
        listeners.toList().forEach { it(event) }
    }

    fun clear() {
        listeners.clear()
    }
}
