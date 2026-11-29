package com.azer.browser

class AzerBrowserPageErrorTracker63(
    private val updater: AzerBrowserPageStateUpdater63,
    private val events: AzerBrowserPageEventBus63
) {
    fun report(tabId: String, message: String) {
        updater.failed(tabId, message)

        events.emit(
            AzerBrowserPageEvent63.Error(
                tabId = tabId,
                message = message
            )
        )
    }
}
