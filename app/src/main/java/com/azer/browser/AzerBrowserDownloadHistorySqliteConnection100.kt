package com.azer.browser

object AzerBrowserDownloadHistorySqliteConnection100 {

    fun create(
        loadAction: () -> List<AzerBrowserDownloadUiItem96>,
        deleteAction: (String) -> Boolean
    ): AzerBrowserDownloadHistoryDataSource99 {
        val port = AzerBrowserDownloadHistorySqlitePortAdapter100(
            loadAction = loadAction,
            deleteAction = deleteAction
        )

        return AzerBrowserDownloadHistorySqliteDataSource100(port)
    }
}
