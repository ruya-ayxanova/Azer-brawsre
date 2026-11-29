package com.azer.browser

data class AzerBrowserTabLifecycle60(
    val tabId: String,
    var state: AzerBrowserTabLifecycleState60 =
        AzerBrowserTabLifecycleState60.CREATED,
    var lastActiveAt: Long = System.currentTimeMillis(),
    var createdAt: Long = System.currentTimeMillis()
)
