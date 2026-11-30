package com.azer.browser

data class AzerBrowserDownloadMonitorConfig74(
    val intervalMillis: Long = 1500L,
    val enabled: Boolean = true,
    val refreshWhenIdle: Boolean = false
) {
    fun normalized(): AzerBrowserDownloadMonitorConfig74 {
        return copy(
            intervalMillis = intervalMillis.coerceIn(1000L, 60000L)
        )
    }
}
