package com.azer.browser

interface AzerWebViewPerformanceObserver54 {

    fun onPagePerformanceStarted()

    fun onPagePerformanceProgress(progress: Int)

    fun onPagePerformanceFinished(
        report: AzerWebViewPerformanceReport54
    )

    fun onRenderUnresponsive()

    fun onRenderRecovered()
}
