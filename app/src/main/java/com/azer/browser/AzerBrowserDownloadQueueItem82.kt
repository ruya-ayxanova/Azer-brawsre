package com.azer.browser

data class AzerBrowserDownloadQueueItem82(
    val id: String,
    val request: AzerBrowserUnifiedDownloadRequest80,
    val priority: Int = 0,
    val addedAt: Long = System.currentTimeMillis(),
    var retryCount: Int = 0
)
