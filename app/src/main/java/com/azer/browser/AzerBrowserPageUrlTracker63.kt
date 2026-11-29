package com.azer.browser

class AzerBrowserPageUrlTracker63(
    private val updater: AzerBrowserPageStateUpdater63,
    private val events: AzerBrowserPageEventBus63
) {
    fun started(tabId: String, url: String) {
        updater.started(tabId, url)

        events.emit(
            AzerBrowserPageEvent63.Started(tabId, url)
        )

        events.emit(
            AzerBrowserPageEvent63.UrlChanged(tabId, url)
        )
    }

    fun finished(tabId: String, url: String) {
        updater.finished(tabId, url)

        events.emit(
            AzerBrowserPageEvent63.Finished(tabId, url)
        )
    }
}
