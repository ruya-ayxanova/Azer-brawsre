package com.azer.browser

class AzerBrowserTabNavigationProgressTracker62(
    private val updater: AzerBrowserTabNavigationUpdater62,
    private val events: AzerBrowserTabNavigationEventBus62
) {

    fun started(tabId: String, url: String) {
        updater.updateUrl(tabId, url)

        events.emit(
            AzerBrowserTabNavigationEvent62.LoadingStarted(tabId)
        )

        events.emit(
            AzerBrowserTabNavigationEvent62.UrlChanged(tabId, url)
        )
    }

    fun progress(tabId: String, value: Int) {
        val safeProgress = value.coerceIn(0, 100)

        updater.updateProgress(tabId, safeProgress)

        events.emit(
            AzerBrowserTabNavigationEvent62.ProgressChanged(
                tabId,
                safeProgress
            )
        )
    }

    fun finished(tabId: String, url: String) {
        updater.finish(tabId)

        events.emit(
            AzerBrowserTabNavigationEvent62.LoadingFinished(
                tabId,
                url
            )
        )
    }

    fun failed(tabId: String, message: String) {
        events.emit(
            AzerBrowserTabNavigationEvent62.NavigationFailed(
                tabId,
                message
            )
        )
    }
}
