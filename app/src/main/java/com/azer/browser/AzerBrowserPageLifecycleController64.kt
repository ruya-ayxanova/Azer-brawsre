package com.azer.browser

class AzerBrowserPageLifecycleController64(
    private val updater: AzerBrowserPageLifecycleUpdater64,
    private val events: AzerBrowserPageLifecycleEventBus64
) {

    fun start(tabId: String, url: String) {
        updater.started(tabId, url)

        events.emit(
            AzerBrowserPageLifecycleEvent64.Started(tabId, url)
        )
    }

    fun progress(tabId: String, value: Int) {
        val safeValue = value.coerceIn(0, 100)

        updater.progress(tabId, safeValue)

        events.emit(
            AzerBrowserPageLifecycleEvent64.Progress(
                tabId,
                safeValue
            )
        )
    }

    fun finish(tabId: String, url: String) {
        updater.finished(tabId, url)

        events.emit(
            AzerBrowserPageLifecycleEvent64.Finished(
                tabId,
                url
            )
        )
    }

    fun fail(tabId: String, message: String) {
        updater.failed(tabId, message)

        events.emit(
            AzerBrowserPageLifecycleEvent64.Failed(
                tabId,
                message
            )
        )
    }

    fun stop(tabId: String) {
        updater.stopped(tabId)

        events.emit(
            AzerBrowserPageLifecycleEvent64.Stopped(tabId)
        )
    }

    fun reset(tabId: String) {
        updater.reset(tabId)
    }
}
