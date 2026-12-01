package com.azer.browser

data class AzerBrowserDownloadQueueBridgeItem87(
    val id: String,
    val url: String,
    val fileName: String,
    var state: AzerBrowserDownloadQueueBridgeState87 =
        AzerBrowserDownloadQueueBridgeState87.WAITING,
    var retries: Int = 0,
    var error: String? = null,
    var downloadedBytes: Long = 0L,
    var totalBytes: Long = -1L
)
