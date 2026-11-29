package com.azer.browser

class AzerBrowserTabContentUrlTracker57(
    private val updater: AzerBrowserTabContentUpdater57
) {

    fun update(tabId: String, url: String?) {
        updater.updateUrl(
            tabId,
            url.orEmpty()
        )
    }
}
