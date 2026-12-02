
package com.azer.browser

class AzerBrowserDownloadHistoryLoader99(
    private val source: AzerBrowserDownloadHistoryDataSource99
) {

    fun load(): AzerBrowserDownloadHistoryLoadResult99 {
        return try {
            AzerBrowserDownloadHistoryLoadResult99(
                items = source.loadItems(),
                success = true
            )
        } catch (error: Exception) {
            AzerBrowserDownloadHistoryLoadResult99(
                items = emptyList(),
                success = false,
                error = error.message ?: "İndirme kayıtları yüklenemedi"
            )
        }
    }
}
