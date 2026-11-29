package com.azer.browser

class AzerBrowserTabContentLoadingTracker57(
    private val updater: AzerBrowserTabContentUpdater57
) {

    fun started(tabId: String) {
        updater.updateLoading(tabId, true)
    }

    fun finished(tabId: String) {
        updater.updateLoading(tabId, false)
    }

    fun reset(tabId: String) {
        updater.updateLoading(tabId, false)
    }
}
