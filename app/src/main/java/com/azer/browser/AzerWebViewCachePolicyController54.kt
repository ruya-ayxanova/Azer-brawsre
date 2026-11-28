package com.azer.browser

import android.webkit.WebView

object AzerWebViewCachePolicyController54 {

    fun enable(webView: WebView) {
        webView.settings.cacheMode =
            android.webkit.WebSettings.LOAD_DEFAULT
    }

    fun preferCache(webView: WebView) {
        webView.settings.cacheMode =
            android.webkit.WebSettings.LOAD_CACHE_ELSE_NETWORK
    }

    fun networkOnly(webView: WebView) {
        webView.settings.cacheMode =
            android.webkit.WebSettings.LOAD_NO_CACHE
    }
}
