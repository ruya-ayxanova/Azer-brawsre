package com.azer.browser

import android.webkit.WebView
import android.webkit.WebViewClient

class AzerWebViewClient52(
    private val onStarted: ((String) -> Unit)? = null,
    private val onFinished: ((String) -> Unit)? = null,
    private val onError: ((String, String) -> Unit)? = null
) : WebViewClient() {

    override fun onPageStarted(
        view: WebView,
        url: String,
        favicon: android.graphics.Bitmap?
    ) {
        super.onPageStarted(view, url, favicon)
        onStarted?.invoke(url)
    }

    override fun onPageFinished(
        view: WebView,
        url: String
    ) {
        super.onPageFinished(view, url)
        onFinished?.invoke(url)
    }

    override fun onReceivedError(
        view: WebView,
        request: android.webkit.WebResourceRequest,
        error: android.webkit.WebResourceError
    ) {
        super.onReceivedError(view, request, error)

        if (request.isForMainFrame) {
            onError?.invoke(
                request.url.toString(),
                error.description.toString()
            )
        }
    }
}
