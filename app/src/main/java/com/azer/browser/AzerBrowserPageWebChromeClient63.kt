package com.azer.browser

import android.webkit.WebChromeClient
import android.webkit.WebView

class AzerBrowserPageWebChromeClient63(
    private val tabId: String,
    private val observer: AzerBrowserPageObserver63
) : WebChromeClient() {

    override fun onProgressChanged(
        view: WebView,
        newProgress: Int
    ) {
        observer.onProgress(tabId, newProgress)
    }

    override fun onReceivedTitle(
        view: WebView,
        title: String?
    ) {
        observer.onTitle(tabId, title)
    }
}
