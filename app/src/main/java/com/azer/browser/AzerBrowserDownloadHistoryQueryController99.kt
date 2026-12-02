
package com.azer.browser

class AzerBrowserDownloadHistoryQueryController99(
    initial: AzerBrowserDownloadHistoryQueryState99 =
        AzerBrowserDownloadHistoryQueryState99()
) {
    private var current = initial

    fun get(): AzerBrowserDownloadHistoryQueryState99 = current

    fun setSearch(value: String) {
        current = current.copy(searchText = value, page = 0)
    }

    fun setCategory(value: String) {
        current = current.copy(category = value, page = 0)
    }

    fun setSortOrder(value: String) {
        current = current.copy(sortOrder = value, page = 0)
    }

    fun setPage(value: Int) {
        current = current.copy(page = value.coerceAtLeast(0))
    }

    fun nextPage(totalPages: Int) {
        if (current.page + 1 < totalPages) {
            current = current.copy(page = current.page + 1)
        }
    }

    fun previousPage() {
        current = current.copy(page = (current.page - 1).coerceAtLeast(0))
    }
}
