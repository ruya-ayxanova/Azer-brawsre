package com.azer.browser

class AzerBrowserDownloadUiStatisticsBuilder70 {

    private val sizeFormatter = AzerBrowserDownloadUiSize70()

    fun build(
        items: List<AzerBrowserDownloadUiItem70>
    ): AzerBrowserDownloadUiStatistics70 {

        val totalBytes = items.sumOf {
            it.totalBytes.coerceAtLeast(0)
        }

        return AzerBrowserDownloadUiStatistics70(
            total = items.size,
            completed = items.count { it.completed },
            downloading = items.count {
                !it.completed && !it.failed
            },
            failed = items.count { it.failed },
            totalSizeText = sizeFormatter.format(totalBytes)
        )
    }
}
