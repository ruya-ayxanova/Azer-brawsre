
package com.azer.browser

class AzerBrowserDownloadHistoryMemoryStateStore99 :
    AzerBrowserDownloadHistoryStateStore99 {

    private var current =
        AzerBrowserDownloadHistoryScreenState98()

    override fun get(): AzerBrowserDownloadHistoryScreenState98 {
        return current
    }

    override fun set(state: AzerBrowserDownloadHistoryScreenState98) {
        current = state
    }
}
