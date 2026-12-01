package com.azer.browser

data class AzerBrowserDownloadQueueConfig82(
    val maxConcurrent: Int = 3,
    val autoStart: Boolean = true,
    val retryFailed: Boolean = false,
    val maxRetries: Int = 2
)
