package com.azer.browser

class AzerBrowserTabContentTitleTracker57(
    private val updater: AzerBrowserTabContentUpdater57
) {

    fun update(tabId: String, title: String?) {
        updater.updateTitle(
            tabId,
            title.orEmpty()
        )
    }
}
