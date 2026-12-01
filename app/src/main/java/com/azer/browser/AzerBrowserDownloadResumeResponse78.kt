package com.azer.browser

data class AzerBrowserDownloadResumeResponse78(
    val responseCode: Int,
    val append: Boolean,
    val startByte: Long,
    val totalBytes: Long,
    val etag: String?,
    val lastModified: String?
)
