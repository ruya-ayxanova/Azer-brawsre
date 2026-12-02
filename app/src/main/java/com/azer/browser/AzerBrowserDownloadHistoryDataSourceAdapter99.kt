
package com.azer.browser

class AzerBrowserDownloadHistoryDataSourceAdapter99(
    private val loadAction: () -> List<AzerBrowserDownloadUiItem96>,
    private val deleteAction: (String) -> Boolean
) : AzerBrowserDownloadHistoryDataSource99 {

    override fun loadItems(): List<AzerBrowserDownloadUiItem96> {
        return loadAction()
    }

    override fun deleteItem(id: String): Boolean {
        return deleteAction(id)
    }
}
