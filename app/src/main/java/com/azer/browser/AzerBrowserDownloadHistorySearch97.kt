
package com.azer.browser

object AzerBrowserDownloadHistorySearch97 {
    fun apply(
        items: List<AzerBrowserDownloadUiItem96>,
        searchText: String
    ): List<AzerBrowserDownloadUiItem96> {
        val query = searchText.trim()
        if (query.isBlank()) return items

        return items.filter {
            it.fileName.contains(query, ignoreCase = true) ||
            it.url.contains(query, ignoreCase = true) ||
            it.destinationPath.contains(query, ignoreCase = true)
        }
    }
}
