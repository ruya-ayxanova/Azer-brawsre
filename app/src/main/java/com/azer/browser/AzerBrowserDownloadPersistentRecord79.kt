package com.azer.browser

data class AzerBrowserDownloadPersistentRecord79(
    val id: String,
    val url: String,
    val fileName: String,
    val filePath: String,
    val status: AzerBrowserDownloadPersistentStatus79,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val etag: String?,
    val lastModified: String?,
    val createdAt: Long,
    val updatedAt: Long,
    val errorMessage: String? = null
)
