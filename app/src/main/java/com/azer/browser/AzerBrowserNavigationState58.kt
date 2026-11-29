package com.azer.browser

data class AzerBrowserNavigationState58(
    val tabId: String,
    val currentUrl: String = "",
    val canGoBack: Boolean = false,
    val canGoForward: Boolean = false,
    val isLoading: Boolean = false,
    val progress: Int = 0
)
