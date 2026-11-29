package com.azer.browser

data class AzerBrowserPageLifecycleState64(
    val tabId: String,
    val lifecycle: AzerBrowserPageLifecycle64 =
        AzerBrowserPageLifecycle64.IDLE,
    val url: String = "",
    val title: String = "",
    val progress: Int = 0,
    val errorMessage: String? = null,
    val startedAt: Long = 0L,
    val finishedAt: Long = 0L
)
