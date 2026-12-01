package com.azer.browser

data class AzerBrowserDownloadRuntimeConfig81(
    val maxConcurrent: Int = 3,
    val connectTimeout: Int = 15000,
    val readTimeout: Int = 30000,
    val bufferSize: Int = 8192,
    val followRedirects: Boolean = true
)
