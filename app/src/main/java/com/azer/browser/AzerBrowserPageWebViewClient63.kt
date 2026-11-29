package com.azer.browser

import android.graphics.Bitmap
import android.webkit.WebResourceRequest
import android.webkit.WebResourceError
import android.webkit.WebView
import android.webkit.WebViewClient

class AzerBrowserPageWebViewClient63(
    private val tabId: String,
    private val observer: AzerBrowserPageObserver63
) : WebViewClient() {

    override fun onPageStarted(
        view: WebView,
        url: String,
        favicon: Bitmap?
    ) {
        observer.onStarted(tabId, url)
    }

    override fun onPageFinished(
        view: WebView,
        url: String
    ) {
        observer.onFinished(tabId, view)
    }

    override fun onReceivedError(
        view: WebView,
        request: WebResourceRequest,
        error: WebResourceError
    ) {
        if (request.isForMainFrame) {
            observer.onError(
                tabId,
                error.description?.toString() ?: "Sayfa yüklenemedi"
            )
        }
    }
}
