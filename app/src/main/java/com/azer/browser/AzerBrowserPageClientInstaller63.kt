package com.azer.browser

import android.webkit.WebView

class AzerBrowserPageClientInstaller63(
    private val factory: AzerBrowserPageClientFactory63
) {
    fun install(
        tabId: String,
        webView: WebView
    ) {
        webView.webViewClient =
            factory.createWebViewClient(tabId)

        webView.webChromeClient =
            factory.createWebChromeClient(tabId)
    }
}
