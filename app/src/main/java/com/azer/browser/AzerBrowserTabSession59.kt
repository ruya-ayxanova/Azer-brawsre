package com.azer.browser

data class AzerBrowserTabSession59(
    val tabId: String,
    var url: String = "",
    var title: String = "",
    var isActive: Boolean = false,
    var isLoading: Boolean = false,
    var progress: Int = 0,
    var createdAt: Long = System.currentTimeMillis()
)
