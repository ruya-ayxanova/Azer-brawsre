package com.azer.browser

import android.webkit.WebView

class AzerWebViewPerformanceIntegration54(
    private val webView: WebView
) {

    private val manager =
        AzerWebViewPerformanceManager54(webView)

    fun initialize() {
        manager.initialize()
    }

    fun onPageStarted() {
        manager.start()
    }

    fun onProgressChanged(progress: Int) {
        manager.updateProgress(progress)
    }

    fun onPageFinished() {
        manager.finish()
    }

    fun getReport(): AzerWebViewPerformanceReport54 {
        return manager.getReport()
    }
}
