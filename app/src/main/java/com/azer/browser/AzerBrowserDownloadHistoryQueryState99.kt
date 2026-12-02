
package com.azer.browser

data class AzerBrowserDownloadHistoryQueryState99(
    val searchText: String = "",
    val category: String = "ALL",
    val sortOrder: String = "NEWEST",
    val page: Int = 0,
    val pageSize: Int = 20
) {
    fun toQuery(): AzerBrowserDownloadHistoryQuery97 {
        return AzerBrowserDownloadHistoryQuery97(
            searchText = searchText,
            category = category,
            sortOrder = sortOrder,
            page = page,
            pageSize = pageSize
        )
    }
}
