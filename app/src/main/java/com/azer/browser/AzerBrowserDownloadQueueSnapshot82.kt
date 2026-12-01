package com.azer.browser

data class AzerBrowserDownloadQueueSnapshot82(
    val waiting: List<AzerBrowserDownloadQueueItem82>,
    val activeIds: List<String>,
    val completedIds: List<String>,
    val failedIds: List<String>,
    val cancelledIds: List<String>,
    val timestamp: Long = System.currentTimeMillis()
) {
    val totalCount: Int
        get() = waiting.size + activeIds.size +
            completedIds.size + failedIds.size + cancelledIds.size
}
