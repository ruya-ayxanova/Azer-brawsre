package com.azer.browser

class AzerBrowserDownloadUiSearchController71 {

    private var query = ""

    fun setQuery(value: String) {
        query = value.trim()
    }

    fun getQuery(): String = query

    fun clear() {
        query = ""
    }

    fun filter(
        items: List<AzerBrowserDownloadUiItem70>
    ): List<AzerBrowserDownloadUiItem70> {

        if (query.isBlank()) return items

        return items.filter {
            it.name.contains(query, ignoreCase = true) ||
            it.mimeType.contains(query, ignoreCase = true) ||
            it.status.contains(query, ignoreCase = true)
        }
    }
}
