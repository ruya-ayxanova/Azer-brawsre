package com.azer.browser

data class AzerBrowserDownloadAdapterTask85(
    val request: AzerBrowserDownloadAdapterRequest85,
    var state: AzerBrowserDownloadAdapterState85 =
        AzerBrowserDownloadAdapterState85.IDLE,
    var downloadedBytes: Long = 0L,
    var totalBytes: Long = -1L,
    var filePath: String? = null,
    var error: String? = null
)
