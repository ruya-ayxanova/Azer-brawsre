package com.azer.browser

object AzerBrowserDownloadUiFilter96 {

    fun filter(
        items: List<AzerBrowserDownloadUiItem96>,
        query: String
    ): List<AzerBrowserDownloadUiItem96> {

        if (query.isBlank()) return items

        return items.filter {
            it.fileName.contains(query, ignoreCase = true) ||
                it.url.contains(query, ignoreCase = true)
        }
    }
}
