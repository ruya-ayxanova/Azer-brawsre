package com.azer.browser

data class AzerBrowserPageState63(
    val tabId: String,
    val url: String = "",
    val title: String = "",
    val progress: Int = 0,
    val loading: Boolean = false,
    val error: String? = null,
    val updatedAt: Long = System.currentTimeMillis()
)
