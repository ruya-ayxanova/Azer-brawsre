
package com.azer.browser

interface AzerBrowserDownloadHistoryDataSource99 {
    fun loadItems(): List<AzerBrowserDownloadUiItem96>
    fun deleteItem(id: String): Boolean
}
