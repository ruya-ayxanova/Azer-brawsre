package com.azer.browser

data class AzerBrowserDownloadMonitorSnapshot74(
    val records: List<AzerBrowserDownloadRecord73>,
    val progressItems: List<AzerBrowserDownloadProgressSnapshot74>,
    val activeCount: Int,
    val completedCount: Int,
    val failedCount: Int,
    val capturedAt: Long = System.currentTimeMillis()
)
