package com.azer.browser

class AzerBrowserPageProgressTracker63(
    private val updater: AzerBrowserPageStateUpdater63,
    private val events: AzerBrowserPageEventBus63
) {
    fun update(tabId: String, progress: Int) {
        val value = progress.coerceIn(0, 100)

        updater.progress(tabId, value)

        events.emit(
            AzerBrowserPageEvent63.Progress(tabId, value)
        )
    }
}
