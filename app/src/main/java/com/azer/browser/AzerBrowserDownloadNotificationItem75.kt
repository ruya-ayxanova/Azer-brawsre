package com.azer.browser

data class AzerBrowserDownloadNotificationItem75(
    val downloadId: Long,
    val fileName: String,
    val type: AzerBrowserDownloadNotificationType75,
    val message: String,
    val createdAt: Long = System.currentTimeMillis()
)
