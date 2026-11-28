package com.azer.browser

class AzerBrowserTabWebViewEventBus56 {

    private val listeners =
        mutableListOf<(AzerBrowserTabWebViewEvent56) -> Unit>()

    fun subscribe(
        listener: (AzerBrowserTabWebViewEvent56) -> Unit
    ) {
        listeners.add(listener)
    }

    fun publish(event: AzerBrowserTabWebViewEvent56) {
        listeners.toList().forEach { listener ->
            listener(event)
        }
    }

    fun unsubscribe(
        listener: (AzerBrowserTabWebViewEvent56) -> Unit
    ) {
        listeners.remove(listener)
    }

    fun clear() {
        listeners.clear()
    }
}
