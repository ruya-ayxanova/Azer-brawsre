package com.azer.browser

object AzerBrowserDownloadUiCategoryFilter96 {

    fun filter(
        items: List<AzerBrowserDownloadUiItem96>,
        category: AzerBrowserDownloadUiCategory96
    ): List<AzerBrowserDownloadUiItem96> {

        return when (category) {
            AzerBrowserDownloadUiCategory96.ALL -> items

            AzerBrowserDownloadUiCategory96.ACTIVE -> items.filter {
                it.status == "RUNNING" || it.status == "QUEUED"
            }

            AzerBrowserDownloadUiCategory96.COMPLETED -> items.filter {
                it.status == "COMPLETED"
            }

            AzerBrowserDownloadUiCategory96.FAILED -> items.filter {
                it.status == "FAILED" ||
                    it.status == "INTERRUPTED"
            }
        }
    }
}
