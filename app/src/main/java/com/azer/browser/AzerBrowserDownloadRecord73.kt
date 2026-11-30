package com.azer.browser

data class AzerBrowserDownloadRecord73(
    val id: Long,
    val fileName: String,
    val sourceUrl: String,
    val localUri: String?,
    val mimeType: String?,
    val status: AzerBrowserDownloadRecordStatus73,
    val progress: Int,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val reason: Int,
    val updatedAt: Long
)
