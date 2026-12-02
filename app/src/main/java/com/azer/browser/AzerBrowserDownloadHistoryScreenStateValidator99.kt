
package com.azer.browser

object AzerBrowserDownloadHistoryScreenStateValidator99 {

    fun validate(
        state: AzerBrowserDownloadHistoryScreenState98
    ): Boolean {
        if (state.searchText.length > 500) return false

        val allowedCategories = setOf(
            "ALL", "ACTIVE", "COMPLETED", "FAILED", "CANCELLED"
        )

        val allowedSortOrders = setOf(
            "NEWEST", "OLDEST", "NAME_ASC", "NAME_DESC"
        )

        return state.category in allowedCategories &&
            state.sortOrder in allowedSortOrders &&
            state.items.all { it.id.isNotBlank() }
    }
}
