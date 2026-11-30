package com.azer.browser

data class AzerBrowserDownloadUiItem70(
    val id: Long,
    val name: String,
    val url: String,
    val status: String,
    val progress: Int,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val mimeType: String,
    val completed: Boolean,
    val failed: Boolean
)
