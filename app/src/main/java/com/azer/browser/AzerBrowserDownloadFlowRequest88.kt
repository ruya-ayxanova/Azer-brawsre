package com.azer.browser

data class AzerBrowserDownloadFlowRequest88(
    val id: String,
    val url: String,
    val destinationPath: String,
    val headers: Map<String, String> = emptyMap()
)
