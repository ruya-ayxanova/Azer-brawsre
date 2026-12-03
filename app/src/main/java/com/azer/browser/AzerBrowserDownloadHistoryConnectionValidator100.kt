
package com.azer.browser

object AzerBrowserDownloadHistoryConnectionValidator100 {

    fun validate(
        items: List<AzerBrowserDownloadUiItem96>
    ): Boolean {
        val ids = items.map { it.id }

        return ids.all { it.isNotBlank() } &&
            ids.distinct().size == ids.size
    }
}
