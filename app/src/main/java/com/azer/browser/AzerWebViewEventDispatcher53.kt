package com.azer.browser

class AzerWebViewEventDispatcher53(
    private val bridge: AzerWebViewEventBridge53
) {

    fun dispatchStarted(url: String) {
        bridge.pageStarted(url)
    }

    fun dispatchFinished(url: String) {
        bridge.pageFinished(url)
    }

    fun dispatchProgress(progress: Int) {
        bridge.progressChanged(progress)
    }

    fun dispatchError(url: String, message: String) {
        bridge.pageError(url, message)
    }

    fun dispatchTitle(title: String) {
        bridge.titleChanged(title)
    }
}
