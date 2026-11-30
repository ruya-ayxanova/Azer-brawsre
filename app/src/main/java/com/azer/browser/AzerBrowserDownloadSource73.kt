package com.azer.browser

data class AzerBrowserDownloadSource73(
    val systemId: Long,
    val title: String,
    val description: String,
    val uri: String,
    val localUri: String?,
    val mimeType: String?,
    val status: Int,
    val reason: Int,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val lastModified: Long
)
