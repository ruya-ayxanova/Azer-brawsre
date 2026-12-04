package com.azer.browser

class AzerBrowserDownloadHistorySqlitePortAdapter100(
    private val loadAction: () -> List<AzerBrowserDownloadUiItem96>,
    private val deleteAction: (String) -> Boolean
) {

    fun load(): List<AzerBrowserDownloadUiItem96> = loadAction()

    fun delete(id: String): Boolean = deleteAction(id)
}
