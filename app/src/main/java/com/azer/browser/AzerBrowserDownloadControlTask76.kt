package com.azer.browser

data class AzerBrowserDownloadControlTask76(
    val id: String,
    val url: String,
    val fileName: String,
    val status: AzerBrowserDownloadControlStatus76,
    val downloadedBytes: Long = 0L,
    val totalBytes: Long = -1L,
    val supportsResume: Boolean = false,
    val systemDownloadId: Long? = null
)
