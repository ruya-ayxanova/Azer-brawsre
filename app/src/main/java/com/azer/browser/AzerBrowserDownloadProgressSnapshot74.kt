package com.azer.browser

data class AzerBrowserDownloadProgressSnapshot74(
    val id: Long,
    val fileName: String,
    val status: AzerBrowserDownloadRecordStatus73,
    val progress: Int,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val updatedAt: Long
)
