package com.azer.browser

data class AzerBrowserDownloadRuntimeHealth92(
    val connected: Boolean,
    val activeTasks: Int,
    val registryAvailable: Boolean,
    val checkedAt: Long = System.currentTimeMillis()
) {
    val healthy: Boolean
        get() = connected && registryAvailable
}
