package com.azer.browser

data class AzerBrowserDownloadFileInfo69(
    val id: Long,
    val name: String,
    val mime: String,
    val size: Long,
    val downloaded: Long,
    val uri: String?,
    val statusText: String,
    val progress: Int,
    val completed: Boolean,
    val exists: Boolean
)
