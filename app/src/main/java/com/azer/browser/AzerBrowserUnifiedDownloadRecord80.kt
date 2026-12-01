package com.azer.browser

data class AzerBrowserUnifiedDownloadRecord80(
    val id: String,
    val url: String,
    val fileName: String,
    val destinationPath: String,
    val mimeType: String,
    val status: AzerBrowserUnifiedDownloadStatus80,
    val downloadedBytes: Long = 0,
    val totalBytes: Long = -1,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val error: String? = null
)
