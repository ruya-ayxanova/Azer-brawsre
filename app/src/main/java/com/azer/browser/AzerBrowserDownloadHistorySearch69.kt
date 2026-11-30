package com.azer.browser

class AzerBrowserDownloadHistorySearch69 {

    fun search(
        items: List<AzerBrowserDownloadHistoryItem69>,
        query: String
    ): List<AzerBrowserDownloadHistoryItem69> {

        val q = query.trim()

        if (q.isEmpty()) return items

        return items.filter { item ->
            item.fileName.contains(q, ignoreCase = true) ||
            item.title.contains(q, ignoreCase = true) ||
            item.mimeType.contains(q, ignoreCase = true)
        }
    }
}
