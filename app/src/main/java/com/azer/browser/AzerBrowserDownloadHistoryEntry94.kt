package com.azer.browser

data class AzerBrowserDownloadHistoryEntry94(
    val id: String,
    val fileName: String,
    val url: String,
    val destinationPath: String,
    val status: String,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val completedAt: Long?,
    val error: String?
)
