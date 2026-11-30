package com.azer.browser

data class AzerBrowserDownloadEngineConfig77(
    val connectTimeoutMs: Int = 15000,
    val readTimeoutMs: Int = 20000,
    val bufferSize: Int = 8192,
    val userAgent: String = "AzerBrowser/1.0",
    val maxRedirects: Int = 10
)
