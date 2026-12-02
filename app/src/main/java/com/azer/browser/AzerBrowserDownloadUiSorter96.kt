package com.azer.browser

object AzerBrowserDownloadUiSorter96 {

    fun newestFirst(
        items: List<AzerBrowserDownloadUiItem96>
    ): List<AzerBrowserDownloadUiItem96> {
        return items.sortedByDescending { it.updatedAt }
    }
}
