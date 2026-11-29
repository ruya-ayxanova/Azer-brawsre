package com.azer.browser

data class AzerBrowserTabLifecycleMemoryPolicy60(
    val pauseBackgroundTabs: Boolean = true,
    val stopBackgroundLoading: Boolean = false,
    val maximumTabs: Int = 20,
    val cleanupOnClose: Boolean = true
)
