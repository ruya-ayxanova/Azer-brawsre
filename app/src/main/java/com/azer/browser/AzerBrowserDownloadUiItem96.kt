package com.azer.browser

data class AzerBrowserDownloadUiItem96(
    val id: String,
    val fileName: String,
    val url: String,
    val destinationPath: String,
    val status: String,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val progress: Int,
    val error: String?,
    val updatedAt: Long
)
