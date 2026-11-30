
package com.azer.browser

data class AzerBrowserDownloadProgress67(
    val downloadId: String,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val percentage: Int,
    val bytesPerSecond: Long,
    val remainingSeconds: Long?
)
