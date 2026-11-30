package com.azer.browser

class AzerBrowserDownloadRecordController73(
    private val repository: AzerBrowserDownloadRecordRepository73
) {

    private var allRecords =
        emptyList<AzerBrowserDownloadRecord73>()

    private var query =
        AzerBrowserDownloadRecordQuery73()

    fun refresh(): AzerBrowserDownloadRecordSnapshot73 {
        allRecords = repository.loadAll()
        return snapshot()
    }

    fun setSearch(value: String): AzerBrowserDownloadRecordSnapshot73 {
        query = query.copy(searchText = value)
        return snapshot()
    }

    fun setStatus(
        status: AzerBrowserDownloadRecordStatus73?
    ): AzerBrowserDownloadRecordSnapshot73 {
        query = query.copy(status = status)
        return snapshot()
    }

    fun setSort(
        sort: AzerBrowserDownloadSort73
    ): AzerBrowserDownloadRecordSnapshot73 {
        query = query.copy(sort = sort)
        return snapshot()
    }

    fun snapshot(): AzerBrowserDownloadRecordSnapshot73 {
        return AzerBrowserDownloadRecordSnapshot73(
            allRecords = allRecords,
            visibleRecords = AzerBrowserDownloadRecordProcessor73.process(
                allRecords,
                query
            ),
            statistics = AzerBrowserDownloadRecordStatisticsBuilder73
                .build(allRecords),
            query = query,
            updatedAt = System.currentTimeMillis()
        )
    }
}
