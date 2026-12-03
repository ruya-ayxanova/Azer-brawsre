
package com.azer.browser

class AzerBrowserDownloadHistorySqliteDataSource100(
    private val port: AzerBrowserDownloadHistorySqlitePort100
) : AzerBrowserDownloadHistoryDataSource99 {

    override fun loadItems(): List<AzerBrowserDownloadUiItem96> {
        return AzerBrowserDownloadHistorySqliteMapper100.map(
            port.getAllHistory()
        )
    }

    override fun deleteItem(id: String): Boolean {
        return port.deleteHistory(id)
    }
}
