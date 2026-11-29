package com.azer.browser

data class AzerBrowserPageLifecycleSnapshot64(
    val totalPages: Int,
    val loadingPages: Int,
    val finishedPages: Int,
    val failedPages: Int,
    val states: List<AzerBrowserPageLifecycleState64>
)
