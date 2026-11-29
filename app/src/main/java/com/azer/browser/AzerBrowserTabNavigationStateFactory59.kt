package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabNavigationStateFactory59 {

    fun create(
        id: String,
        webView: WebView,
        loading: Boolean,
        progress: Int
    ) = AzerBrowserTabNavigationState59(
        tabId = id,
        url = webView.url.orEmpty(),
        title = webView.title.orEmpty(),
        loading = loading,
        progress = progress.coerceIn(0, 100),
        canGoBack = webView.canGoBack(),
        canGoForward = webView.canGoForward()
    )
}
