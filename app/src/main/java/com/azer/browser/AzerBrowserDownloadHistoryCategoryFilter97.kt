
package com.azer.browser

object AzerBrowserDownloadHistoryCategoryFilter97 {

    fun apply(
        items: List<AzerBrowserDownloadUiItem96>,
        category: AzerBrowserDownloadHistoryCategory97
    ): List<AzerBrowserDownloadUiItem96> {
        return when (category) {
            AzerBrowserDownloadHistoryCategory97.ALL -> items

            AzerBrowserDownloadHistoryCategory97.ACTIVE ->
                items.filter {
                    it.status.name == "RUNNING" ||
                    it.status.name == "QUEUED" ||
                    it.status.name == "PAUSED"
                }

            AzerBrowserDownloadHistoryCategory97.COMPLETED ->
                items.filter { it.status.name == "COMPLETED" }

            AzerBrowserDownloadHistoryCategory97.FAILED ->
                items.filter {
                    it.status.name == "FAILED" ||
                    it.status.name == "INTERRUPTED"
                }

            AzerBrowserDownloadHistoryCategory97.CANCELLED ->
                items.filter { it.status.name == "CANCELLED" }
        }
    }
}
