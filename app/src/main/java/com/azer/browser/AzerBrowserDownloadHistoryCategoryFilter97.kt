package com.azer.browser

object AzerBrowserDownloadHistoryCategoryFilter97 {

    private fun statusOf(item: AzerBrowserDownloadUiItem96): String {
        return item.status.toString()
    }

    fun apply(
        items: List<AzerBrowserDownloadUiItem96>,
        category: AzerBrowserDownloadHistoryCategory97
    ): List<AzerBrowserDownloadUiItem96> {
        return when (category) {
            AzerBrowserDownloadHistoryCategory97.ALL -> items

            AzerBrowserDownloadHistoryCategory97.ACTIVE ->
                items.filter {
                    val s = statusOf(it)
                    s == "RUNNING" || s == "QUEUED" || s == "PAUSED"
                }

            AzerBrowserDownloadHistoryCategory97.COMPLETED ->
                items.filter { statusOf(it) == "COMPLETED" }

            AzerBrowserDownloadHistoryCategory97.FAILED ->
                items.filter {
                    val s = statusOf(it)
                    s == "FAILED" || s == "INTERRUPTED"
                }

            AzerBrowserDownloadHistoryCategory97.CANCELLED ->
                items.filter { statusOf(it) == "CANCELLED" }
        }
    }
}
