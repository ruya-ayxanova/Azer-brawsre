
package com.azer.browser

object AzerBrowserDownloadHistoryPageInfoFactory97 {

    fun create(
        totalItems: Int,
        page: Int,
        pageSize: Int
    ): AzerBrowserDownloadHistoryPageInfo97 {
        val safePage = page.coerceAtLeast(0)
        val safeSize = pageSize.coerceIn(1, 100)
        val pages = if (totalItems <= 0) 0
        else (totalItems + safeSize - 1) / safeSize

        return AzerBrowserDownloadHistoryPageInfo97(
            currentPage = safePage,
            pageSize = safeSize,
            totalItems = totalItems,
            totalPages = pages,
            hasPrevious = safePage > 0,
            hasNext = safePage + 1 < pages
        )
    }
}
