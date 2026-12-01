package com.azer.browser

data class AzerBrowserUnifiedDownloadRequest80(
    val url: String,
    val fileName: String,
    val destinationPath: String,
    val mimeType: String = "application/octet-stream",
    val headers: Map<String, String> = emptyMap()
)
