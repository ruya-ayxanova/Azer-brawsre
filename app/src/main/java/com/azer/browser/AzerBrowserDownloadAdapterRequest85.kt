package com.azer.browser

data class AzerBrowserDownloadAdapterRequest85(
    val id: String,
    val url: String,
    val fileName: String,
    val headers: Map<String, String> = emptyMap()
)
