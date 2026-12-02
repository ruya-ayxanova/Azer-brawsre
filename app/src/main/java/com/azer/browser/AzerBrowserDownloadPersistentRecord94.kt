package com.azer.browser

data class AzerBrowserDownloadPersistentRecord94(
    val id: String,
    val url: String,
    val fileName: String,
    val destinationPath: String,
    val mimeType: String,
    val status: String,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val createdAt: Long,
    val updatedAt: Long,
    val error: String?
)
