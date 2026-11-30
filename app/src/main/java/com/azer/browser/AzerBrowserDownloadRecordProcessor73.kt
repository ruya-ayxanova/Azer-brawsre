package com.azer.browser

object AzerBrowserDownloadRecordProcessor73 {

    fun process(
        records: List<AzerBrowserDownloadRecord73>,
        query: AzerBrowserDownloadRecordQuery73
    ): List<AzerBrowserDownloadRecord73> {

        val searched = AzerBrowserDownloadRecordSearch73.search(
            records,
            query.searchText
        )

        val filtered = AzerBrowserDownloadRecordFilter73.apply(
            searched,
            query.status
        )

        return AzerBrowserDownloadRecordSorter73.sort(
            filtered,
            query.sort
        )
    }
}
