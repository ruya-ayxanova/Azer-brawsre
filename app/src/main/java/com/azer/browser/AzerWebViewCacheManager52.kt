package com.azer.browser

import android.webkit.WebView

class AzerWebViewCacheManager52(
    private val webView: WebView
) {

    fun clearMemoryCache() {
        webView.clearCache(false)
    }

    fun clearAllCache() {
        webView.clearCache(true)
    }

    fun clearHistory() {
        webView.clearHistory()
    }

    fun clearFormData() {
        webView.clearFormData()
    }
}
