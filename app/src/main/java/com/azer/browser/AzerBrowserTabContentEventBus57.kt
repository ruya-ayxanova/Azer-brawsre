package com.azer.browser

class AzerBrowserTabContentEventBus57 {

    private val listeners =
        mutableListOf<(AzerBrowserTabContentEvent57) -> Unit>()

    fun subscribe(
        listener: (AzerBrowserTabContentEvent57) -> Unit
    ) {
        listeners.add(listener)
    }

    fun unsubscribe(
        listener: (AzerBrowserTabContentEvent57) -> Unit
    ) {
        listeners.remove(listener)
    }

    fun publish(event: AzerBrowserTabContentEvent57) {
        listeners.toList().forEach {
            it(event)
        }
    }

    fun clear() {
        listeners.clear()
    }
}
