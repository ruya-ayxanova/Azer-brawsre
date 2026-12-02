
package com.azer.browser

data class AzerBrowserDownloadBackendRuntimeHealth91(
    val connected: Boolean,
    val activeTasks: Int,
    val maximumTasks: Int
) {

    val hasCapacity: Boolean
        get() = connected && activeTasks < maximumTasks
}
