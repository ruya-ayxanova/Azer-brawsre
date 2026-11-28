package com.azer.browser

import android.webkit.WebView

class AzerWebViewEngineDiagnostics52(
    private val webView: WebView
) {

    fun currentUrl(): String? {
        return webView.url
    }

    fun currentTitle(): String? {
        return webView.title
    }

    fun progress(): Int {
        return webView.progress
    }

    fun isLoading(): Boolean {
        return webView.progress < 100
    }

    fun backAvailable(): Boolean {
        return webView.canGoBack()
    }

    fun forwardAvailable(): Boolean {
        return webView.canGoForward()
    }
}
