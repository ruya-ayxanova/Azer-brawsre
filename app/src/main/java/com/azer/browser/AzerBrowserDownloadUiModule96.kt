package com.azer.browser

class AzerBrowserDownloadUiModule96(
    history: AzerBrowserDownloadSqliteHistoryService95
) {

    val controller: AzerBrowserDownloadUiController96 =
        AzerBrowserDownloadUiFactory96().create(history)

    fun open(): AzerBrowserDownloadUiState96 {
        return controller.open()
    }

    fun refresh(): List<AzerBrowserDownloadUiItem96> {
        return controller.refresh()
    }

    fun search(query: String): List<AzerBrowserDownloadUiItem96> {
        return controller.search(query)
    }

    fun delete(id: String): Boolean {
        return controller.delete(id)
    }
}
