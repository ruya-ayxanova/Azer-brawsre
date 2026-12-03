
package com.azer.browser

interface AzerBrowserDownloadHistorySqlitePort100 {
    fun getAllHistory(): List<AzerBrowserHistoryEntry94>
    fun deleteHistory(id: String): Boolean
}
