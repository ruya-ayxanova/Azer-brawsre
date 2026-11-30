package com.azer.browser

data class AzerBrowserDownloadEngineRequest77(
    val id: String,
    val url: String,
    val fileName: String,
    val destinationPath: String,
    val headers: Map<String, String> = emptyMap()
)
