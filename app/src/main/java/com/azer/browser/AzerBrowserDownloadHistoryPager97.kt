
package com.azer.browser

object AzerBrowserDownloadHistoryPager97 {

    fun apply(
        items: List<AzerBrowserDownloadUiItem96>,
        page: Int,
        pageSize: Int
    ): List<AzerBrowserDownloadUiItem96> {
        val safePage = page.coerceAtLeast(0)
        val safeSize = pageSize.coerceIn(1, 100)
        val start = safePage * safeSize

        if (start >= items.size) return emptyList()

        return items.drop(start).take(safeSize)
    }
}
