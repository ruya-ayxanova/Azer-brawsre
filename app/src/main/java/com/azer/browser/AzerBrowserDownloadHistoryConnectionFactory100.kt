
package com.azer.browser

object AzerBrowserDownloadHistoryConnectionFactory100 {

    fun create(
        source: AzerBrowserDownloadHistoryDataSource99
    ): AzerBrowserDownloadHistoryConnectionService100 {
        return AzerBrowserDownloadHistoryConnectionService100(
            source = source,
            monitor = AzerBrowserDownloadHistoryConnectionMonitor100()
        )
    }
}
