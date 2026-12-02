
package com.azer.browser

object AzerBrowserDownloadHistorySorter97 {

    fun apply(
        items: List<AzerBrowserDownloadUiItem96>,
        sortOrder: String
    ): List<AzerBrowserDownloadUiItem96> {
        return when (sortOrder.uppercase()) {
            "OLDEST" -> items.sortedBy { it.updatedAt }
            "NAME_ASC" -> items.sortedBy { it.fileName.lowercase() }
            "NAME_DESC" -> items.sortedByDescending { it.fileName.lowercase() }
            else -> items.sortedByDescending { it.updatedAt }
        }
    }
}
