package com.azer.browser

data class AzerWebViewPerformanceState54(
    var isActive: Boolean = false,
    var isLoading: Boolean = false,
    var progress: Int = 0,
    var lastUrl: String = "",
    var lastUpdated: Long = System.currentTimeMillis()
) {
    fun updateProgress(value: Int) {
        progress = value.coerceIn(0, 100)
        isLoading = progress < 100
        lastUpdated = System.currentTimeMillis()
    }

    fun reset() {
        isActive = false
        isLoading = false
        progress = 0
        lastUrl = ""
        lastUpdated = System.currentTimeMillis()
    }
}
