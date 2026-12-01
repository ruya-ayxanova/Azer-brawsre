package com.azer.browser

data class AzerBrowserUnifiedDownloadConfig80(
    val maxConcurrentDownloads: Int = 3,
    val autoPersist: Boolean = true,
    val notifyProgress: Boolean = true,
    val retryLimit: Int = 3,
    val retryDelayMillis: Long = 1500L
)
