
package com.azer.browser

object AzerBrowserDownloadHistoryProcessor97 {

    fun process(
        source: List<AzerBrowserDownloadUiItem96>,
        originalQuery: AzerBrowserDownloadHistoryQuery97
    ): AzerBrowserDownloadHistoryResult97 {
        val query = AzerBrowserDownloadHistoryQueryNormalizer97.normalize(
            originalQuery
        )

        val category = runCatching {
            AzerBrowserDownloadHistoryCategory97.valueOf(query.category)
        }.getOrDefault(AzerBrowserDownloadHistoryCategory97.ALL)

        val searched = AzerBrowserDownloadHistorySearch97.apply(
            source,
            query.searchText
        )

        val filtered = AzerBrowserDownloadHistoryCategoryFilter97.apply(
            searched,
            category
        )

        val sorted = AzerBrowserDownloadHistorySorter97.apply(
            filtered,
            query.sortOrder
        )

        val pageInfo = AzerBrowserDownloadHistoryPageInfoFactory97.create(
            filtered.size,
            query.page,
            query.pageSize
        )

        val pageItems = AzerBrowserDownloadHistoryPager97.apply(
            sorted,
            query.page,
            query.pageSize
        )

        return AzerBrowserDownloadHistoryResult97(
            items = pageItems,
            pageInfo = pageInfo,
            query = query
        )
    }
}
