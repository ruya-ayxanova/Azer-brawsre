package com.azer.browser

class AzerWebViewEventBridge53 {

    private val observers =
        mutableSetOf<AzerWebViewObserver52>()

    fun add(observer: AzerWebViewObserver52) {
        observers.add(observer)
    }

    fun remove(observer: AzerWebViewObserver52) {
        observers.remove(observer)
    }

    fun pageStarted(url: String) {
        observers.forEach { it.onPageStarted(url) }
    }

    fun pageFinished(url: String) {
        observers.forEach { it.onPageFinished(url) }
    }

    fun progressChanged(value: Int) {
        observers.forEach { it.onProgressChanged(value.coerceIn(0, 100)) }
    }

    fun pageError(url: String, error: String) {
        observers.forEach { it.onPageError(url, error) }
    }

    fun titleChanged(title: String) {
        observers.forEach { it.onTitleChanged(title) }
    }

    fun clear() {
        observers.clear()
    }
}
