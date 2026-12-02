package com.azer.browser

data class AzerBrowserDownloadBootstrapDiagnostics93(
    val state: AzerBrowserDownloadBootstrapState93,
    val activeTasks: Int,
    val registeredCallbacks: Int,
    val runtimeConnected: Boolean,
    val generatedAt: Long = System.currentTimeMillis()
)
