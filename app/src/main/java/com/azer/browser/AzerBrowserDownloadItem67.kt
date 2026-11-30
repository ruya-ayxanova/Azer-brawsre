
package com.azer.browser

data class AzerBrowserDownloadItem67(
    val id: String,
    val url: String,
    val fileName: String,
    val mimeType: String?,
    val totalBytes: Long,
    val downloadedBytes: Long,
    val status: AzerBrowserDownloadStatus67,
    val createdAt: Long,
    val updatedAt: Long,
    val localPath: String? = null,
    val errorMessage: String? = null
)
