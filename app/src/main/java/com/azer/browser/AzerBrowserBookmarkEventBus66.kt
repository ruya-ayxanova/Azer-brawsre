
package com.azer.browser

class AzerBrowserBookmarkEventBus66 {

    private val listeners =
        mutableSetOf<(AzerBrowserBookmarkEvent66) -> Unit>()

    fun subscribe(
        listener: (AzerBrowserBookmarkEvent66) -> Unit
    ) {
        listeners.add(listener)
    }

    fun unsubscribe(
        listener: (AzerBrowserBookmarkEvent66) -> Unit
    ) {
        listeners.remove(listener)
    }

    fun emit(event: AzerBrowserBookmarkEvent66) {
        listeners.toList().forEach { listener ->
            try {
                listener(event)
            } catch (_: Exception) {
            }
        }
    }

    fun clear() {
        listeners.clear()
    }
}
