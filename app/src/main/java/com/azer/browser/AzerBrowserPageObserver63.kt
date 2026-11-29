package com.azer.browser

import android.webkit.WebView

class AzerBrowserPageObserver63(
    private val urlTracker: AzerBrowserPageUrlTracker63,
    private val titleTracker: AzerBrowserPageTitleTracker63,
    private val progressTracker: AzerBrowserPageProgressTracker63,
    private val errorTracker: AzerBrowserPageErrorTracker63
) {
    fun onStarted(tabId: String, url: String) {
        urlTracker.started(tabId, url)
    }

    fun onProgress(tabId: String, progress: Int) {
        progressTracker.update(tabId, progress)
    }

    fun onTitle(tabId: String, title: String?) {
        titleTracker.update(tabId, title)
    }

    fun onFinished(tabId: String, webView: WebView) {
        urlTracker.finished(
            tabId,
            webView.url ?: ""
        )
    }

    fun onError(tabId: String, message: String) {
        errorTracker.report(tabId, message)
    }
}
