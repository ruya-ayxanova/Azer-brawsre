package com.azer.browser

data class AzerWebViewPerformanceReport54(
    val pageLoadTime: Long,
    val progress: Int,
    val memoryUsagePercent: Int,
    val errorCount: Int,
    val renderState: AzerWebViewRenderState54,
    val timestamp: Long = System.currentTimeMillis()
) {
    fun isHealthy(): Boolean {
        return progress >= 100 &&
                errorCount == 0 &&
                renderState !=
                AzerWebViewRenderState54.UNRESPONSIVE &&
                renderState !=
                AzerWebViewRenderState54.FAILED
    }
}
