package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabNavigationWebViewObserver62(
    private val tracker:
        AzerBrowserTabNavigationProgressTracker62,
    private val history:
        AzerBrowserTabNavigationHistoryAdapter62,
    private val updater:
        AzerBrowserTabNavigationUpdater62
) {

    fun onPageStarted(tabId: String, url: String) {
        tracker.started(tabId, url)
    }

    fun onProgressChanged(
        tabId: String,
        progress: Int
    ) {
        tracker.progress(tabId, progress)
    }

    fun onPageFinished(
        tabId: String,
        webView: WebView
    ) {
        val url = webView.url ?: ""

        tracker.finished(tabId, url)

        history.update(
            tabId = tabId,
            webView = webView,
            updater = updater
        )
    }

    fun onHistoryChanged(
        tabId: String,
        webView: WebView
    ) {
        history.update(
            tabId = tabId,
            webView = webView,
            updater = updater
        )
    }

    fun onError(
        tabId: String,
        description: String
    ) {
        tracker.failed(tabId, description)
    }
}
