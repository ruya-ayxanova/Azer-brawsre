package com.azer.browser

data class AzerBrowserDownloadIntegrationItem84(
    val id: String,
    val url: String,
    val fileName: String,
    var status: AzerBrowserDownloadIntegrationStatus84 =
        AzerBrowserDownloadIntegrationStatus84.WAITING,
    var error: String? = null,
    var completedBytes: Long = 0L,
    var totalBytes: Long = -1L
)
