
package com.azer.browser

data class AzerBrowserDownloadHistoryScreenState98(
    val items: List<AzerBrowserDownloadUiItem96> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null,
    val searchText: String = "",
    val category: String = "ALL",
    val sortOrder: String = "NEWEST",
    val selectedIds: Set<String> = emptySet(),
    val summary: AzerBrowserDownloadHistorySummary97? = null
)
