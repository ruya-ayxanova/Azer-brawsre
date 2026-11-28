package com.azer.browser

import android.webkit.WebView

data class AzerBrowserTabWebViewEntry56(
    val tabId: String,
    val webView: WebView,
    val createdAt: Long = System.currentTimeMillis(),
    var isActive: Boolean = false
)
