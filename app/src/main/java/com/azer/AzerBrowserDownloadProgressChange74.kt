package com.azer.browser

data class AzerBrowserDownloadProgressChange74(
    val id: Long,
    val oldProgress: Int?,
    val newProgress: Int,
    val oldStatus: AzerBrowserDownloadRecordStatus73?,
    val newStatus: AzerBrowserDownloadRecordStatus73,
    val statusChanged: Boolean,
    val progressChanged: Boolean
)
