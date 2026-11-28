package com.azer.browser

class AzerWebViewEventCoordinator53 {

    val bridge = AzerWebViewEventBridge53()
    val state = AzerWebViewEventState53()
    val logger = AzerWebViewEventLogger53()
    val monitor = AzerWebViewEventMonitor53()
    val progress = AzerWebViewProgressController53()
    val titleTracker = AzerWebViewTitleTracker53()
    val pageTracker = AzerWebViewPageTracker53()
    val errorTracker = AzerWebViewErrorTracker53()
    val loadingEvents = AzerWebViewLoadingEvents53()

    fun onStarted(url: String) {
        state.url = url
        state.loading = true
        state.progress = 0
        state.error = null

        pageTracker.updateUrl(url)
        progress.reset()
        loadingEvents.start()
        monitor.started()
        logger.log("Page started: $url")
    }

    fun onProgress(value: Int) {
        state.progress = value.coerceIn(0, 100)
        progress.update(value)
    }

    fun onTitle(title: String) {
        state.title = title
        titleTracker.update(title)
        pageTracker.updateTitle(title)
    }

    fun onFinished(url: String) {
        state.url = url
        state.loading = false
        state.progress = 100

        progress.update(100)
        loadingEvents.finish()
        monitor.finished()
        logger.log("Page finished: $url")
    }

    fun onError(url: String, message: String) {
        state.error = message
        errorTracker.record(url, message)
        monitor.error()
        logger.log("Page error: $url - $message")
    }

    fun clear() {
        state.reset()
        progress.reset()
        titleTracker.clear()
        pageTracker.clear()
        errorTracker.clear()
        loadingEvents.reset()
        logger.clear()
        monitor.reset()
        bridge.clear()
    }
}
