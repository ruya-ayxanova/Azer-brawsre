
package com.azer.browser

class AzerBrowserDownloadHistoryStartup100(
    private val integration: AzerBrowserDownloadHistoryIntegration99
) {

    fun start() {
        integration.open()
    }

    fun refresh() {
        integration.refresh()
    }
}
