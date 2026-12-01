package com.azer.browser

data class AzerBrowserDownloadQueueCompletionRecord83(
    val id: String,
    val state: AzerBrowserDownloadQueueCompletionState83,
    val message: String? = null,
    val updatedAt: Long = System.currentTimeMillis()
)
