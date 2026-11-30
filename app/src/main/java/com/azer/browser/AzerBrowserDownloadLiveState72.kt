package com.azer.browser

data class AzerBrowserDownloadLiveState72(
    val query: String = "",
    val filter: String = "ALL",
    val isRefreshing: Boolean = false,
    val totalItems: Int = 0,
    val visibleItems: Int = 0,
    val revision: Long = 0L
) {
    fun nextRevision(): AzerBrowserDownloadLiveState72 {
        return copy(revision = revision + 1)
    }

    fun normalized(): AzerBrowserDownloadLiveState72 {
        return copy(
            query = query.trim(),
            filter = filter.uppercase(),
            totalItems = totalItems.coerceAtLeast(0),
            visibleItems = visibleItems.coerceAtLeast(0)
        )
    }
}
