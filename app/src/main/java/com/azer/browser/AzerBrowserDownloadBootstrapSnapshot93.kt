package com.azer.browser

data class AzerBrowserDownloadBootstrapSnapshot93(
    val state: AzerBrowserDownloadBootstrapState93,
    val activeTasks: Int,
    val registeredCallbacks: Int,
    val message: String? = null,
    val checkedAt: Long = System.currentTimeMillis()
)
