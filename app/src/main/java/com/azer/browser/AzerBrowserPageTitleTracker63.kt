package com.azer.browser

class AzerBrowserPageTitleTracker63(
    private val updater: AzerBrowserPageStateUpdater63,
    private val events: AzerBrowserPageEventBus63
) {
    fun update(tabId: String, title: String?) {
        val safeTitle = title?.trim().orEmpty()

        updater.title(tabId, safeTitle)

        events.emit(
            AzerBrowserPageEvent63.TitleChanged(
                tabId = tabId,
                title = safeTitle
            )
        )
    }
}
