
package com.azer.browser

object AzerBrowserDownloadHistorySqliteMapper100 {

    fun map(
        entries: List<AzerBrowserHistoryEntry94>
    ): List<AzerBrowserDownloadUiItem96> {
        return entries.map {
            AzerBrowserDownloadUiMapper96.map(it)
        }
    }
}
