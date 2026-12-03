
package com.azer.browser

interface AzerBrowserDownloadHistorySqlitePort100 {
    fun getAllHistory(): List<AzerBrowserDownloadUiItem96>
    fun deleteHistory(id: String): Boolean
}
