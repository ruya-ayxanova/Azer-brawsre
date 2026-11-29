package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabNavigationHistoryAdapter62 {

    fun canGoBack(webView: WebView): Boolean {
        return webView.canGoBack()
    }

    fun canGoForward(webView: WebView): Boolean {
        return webView.canGoForward()
    }

    fun currentUrl(webView: WebView): String {
        return webView.url ?: ""
    }

    fun update(
        tabId: String,
        webView: WebView,
        updater: AzerBrowserTabNavigationUpdater62
    ) {
        updater.setHistory(
            tabId = tabId,
            canGoBack = webView.canGoBack(),
            canGoForward = webView.canGoForward()
        )
    }
}
