package com.azer.browser

class AzerWebViewObserverRegistry53 {

    private val registry =
        mutableSetOf<AzerWebViewObserver52>()

    fun register(observer: AzerWebViewObserver52) {
        registry.add(observer)
    }

    fun unregister(observer: AzerWebViewObserver52) {
        registry.remove(observer)
    }

    fun getObservers(): List<AzerWebViewObserver52> {
        return registry.toList()
    }

    fun clear() {
        registry.clear()
    }

    fun count(): Int = registry.size
}
