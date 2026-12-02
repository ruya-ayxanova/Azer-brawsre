package com.azer.browser

data class AzerBrowserDownloadRuntimeDiagnostics92(
    val connected: Boolean,
    val activeTasks: Int,
    val activeIds: List<String>,
    val healthy: Boolean,
    val checkedAt: Long = System.currentTimeMillis()
)
