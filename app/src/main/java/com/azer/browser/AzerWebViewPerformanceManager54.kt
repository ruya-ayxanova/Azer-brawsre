package com.azer.browser

import android.webkit.WebView

class AzerWebViewPerformanceManager54(
    private val webView: WebView
) {

    val center = AzerWebViewPerformanceCenter54()

    fun initialize() {
        AzerWebViewOptimization54.apply(webView)
        AzerWebViewCachePolicyController54.enable(webView)
    }

    fun start() {
        center.startPage()
    }

    fun updateProgress(value: Int) {
        center.progress(value)
    }

    fun finish() {
        center.finishPage()
    }

    fun getReport(): AzerWebViewPerformanceReport54 {
        return center.report()
    }
}
