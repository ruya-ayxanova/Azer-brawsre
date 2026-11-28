package com.azer.browser

class AzerWebViewPerformanceCenter54 {

    val memory = AzerWebViewMemoryMonitor54()
    val tracker = AzerWebViewPerformanceTracker54()
    val render = AzerWebViewRenderMonitor54()
    val stability = AzerWebViewStabilityMonitor54()
    val responseTime = AzerWebViewResponseTime54()

    fun startPage() {
        tracker.start()
        render.rendering()
    }

    fun finishPage() {
        tracker.finish()
        render.reset()
    }

    fun progress(value: Int) {
        tracker.updateProgress(value)
    }

    fun report(): AzerWebViewPerformanceReport54 {
        return AzerWebViewPerformanceReport54(
            pageLoadTime = tracker.elapsedTime(),
            progress = tracker.progress(),
            memoryUsagePercent = memory.capture().usagePercent(),
            errorCount = stability.errors(),
            renderState = render.getState()
        )
    }

    fun reset() {
        tracker.reset()
        render.reset()
        stability.reset()
        responseTime.clear()
    }
}
