package com.azer.browser

class AzerBrowserTabWebViewBindingEventManager61 {

    private val listeners = mutableListOf<
            (AzerBrowserTabWebViewBindingEvent61) -> Unit
            >()

    fun subscribe(
        listener: (AzerBrowserTabWebViewBindingEvent61) -> Unit
    ) {
        listeners.add(listener)
    }

    fun unsubscribe(
        listener: (AzerBrowserTabWebViewBindingEvent61) -> Unit
    ) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserTabWebViewBindingEvent61) {
        listeners.toList().forEach { listener ->
            listener(event)
        }
    }

    fun clear() {
        listeners.clear()
    }
}
