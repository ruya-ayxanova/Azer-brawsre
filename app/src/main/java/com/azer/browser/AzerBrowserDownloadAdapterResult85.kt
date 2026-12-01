package com.azer.browser

data class AzerBrowserDownloadAdapterResult85(
    val id: String,
    val success: Boolean,
    val filePath: String? = null,
    val error: String? = null,
    val downloadedBytes: Long = 0L,
    val totalBytes: Long = -1L
)
