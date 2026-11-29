package com.azer.browser

data class AzerBrowserTabNavigationState62(
    val tabId: String,
    val currentUrl: String = "",
    val previousUrl: String? = null,
    val loading: Boolean = false,
    val progress: Int = 0,
    val canGoBack: Boolean = false,
    val canGoForward: Boolean = false,
    val lastUpdated: Long = System.currentTimeMillis()
)
