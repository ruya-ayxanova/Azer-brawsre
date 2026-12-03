
package com.azer.browser

data class AzerBrowserDownloadHistoryConnectionConfig100(
    val validateRecords: Boolean = true,
    val allowDelete: Boolean = true,
    val pageSize: Int = 20
) {
    fun normalized(): AzerBrowserDownloadHistoryConnectionConfig100 {
        return copy(
            pageSize = pageSize.coerceIn(1, 100)
        )
    }
}
