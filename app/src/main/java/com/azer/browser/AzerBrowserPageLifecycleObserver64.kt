package com.azer.browser

class AzerBrowserPageLifecycleObserver64(
    private val controller: AzerBrowserPageLifecycleController64
) {

    fun onPageStarted(tabId: String, url: String) {
        controller.start(tabId, url)
    }

    fun onProgressChanged(tabId: String, progress: Int) {
        controller.progress(tabId, progress)
    }

    fun onPageFinished(tabId: String, url: String) {
        controller.finish(tabId, url)
    }

    fun onPageError(tabId: String, message: String) {
        controller.fail(tabId, message)
    }

    fun onPageStopped(tabId: String) {
        controller.stop(tabId)
    }
}
