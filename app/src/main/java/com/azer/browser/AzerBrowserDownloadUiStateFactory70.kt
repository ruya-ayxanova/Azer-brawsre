package com.azer.browser

class AzerBrowserDownloadUiStateFactory70 {

    private val mapper = AzerBrowserDownloadUiMapper70()

    private val statisticsBuilder =
        AzerBrowserDownloadUiStatisticsBuilder70()

    fun create(
        items: List<AzerBrowserDownloadHistoryItem69>,
        filter: AzerBrowserDownloadUiFilter70 =
            AzerBrowserDownloadUiFilter70.ALL,
        loading: Boolean = false,
        error: String? = null
    ): AzerBrowserDownloadUiSnapshot70 {

        val mapped = mapper.mapAll(items)

        val filtered = AzerBrowserDownloadUiFilterEngine70()
            .apply(mapped, filter)

        val state = AzerBrowserDownloadUiState70(
            items = filtered,
            loading = loading,
            error = error
        )

        return AzerBrowserDownloadUiSnapshot70(
            state = state,
            statistics = statisticsBuilder.build(mapped),
            filter = filter,
            lastRefresh = System.currentTimeMillis()
        )
    }
}
