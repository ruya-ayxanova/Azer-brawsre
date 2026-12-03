
package com.azer.browser

class AzerBrowserDownloadHistoryConnectionMonitor100 {

    private var state = AzerBrowserDownloadHistoryConnectionState100()

    fun success(count: Int) {
        state = AzerBrowserDownloadHistoryConnectionState100(
            connected = true,
            lastLoadedCount = count.coerceAtLeast(0)
        )
    }

    fun failure(message: String) {
        state = state.copy(
            connected = false,
            error = message
        )
    }

    fun snapshot(): AzerBrowserDownloadHistoryConnectionState100 {
        return state
    }
}
