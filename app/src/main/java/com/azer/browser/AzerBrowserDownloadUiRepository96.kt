package com.azer.browser

class AzerBrowserDownloadUiRepository96(
    private val history: AzerBrowserDownloadSqliteHistoryService95
) {

    fun load(): List<AzerBrowserDownloadUiItem96> {
        return AzerBrowserDownloadUiSorter96.newestFirst(
            history.getAll().map {
                AzerBrowserDownloadUiMapper96.map(it)
            }
        )
    }

    fun delete(id: String): Boolean {
        return history.delete(id)
    }

    fun find(id: String): AzerBrowserDownloadUiItem96? {
        return history.find(id)?.let {
            AzerBrowserDownloadUiMapper96.map(it)
        }
    }
}
