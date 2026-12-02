
package com.azer.browser

object AzerBrowserDownloadHistoryQueryNormalizer97 {
    fun normalize(query: AzerBrowserDownloadHistoryQuery97): AzerBrowserDownloadHistoryQuery97 {
        return query.copy(
            searchText = query.searchText.trim(),
            category = query.category.trim().uppercase().ifBlank { "ALL" },
            sortOrder = query.sortOrder.trim().uppercase().ifBlank { "NEWEST" },
            page = query.page.coerceAtLeast(0),
            pageSize = query.pageSize.coerceIn(1, 100)
        )
    }
}
