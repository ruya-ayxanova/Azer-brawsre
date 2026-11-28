package com.azer.browser

import android.webkit.WebView

class AzerWebViewEngineController52(
    private val webView: WebView
) {

    fun open(url: String) {
        webView.loadUrl(url)
    }

    fun refresh() {
        webView.reload()
    }

    fun stop() {
        webView.stopLoading()
    }

    fun back(): Boolean {
        if (!webView.canGoBack()) return false
        webView.goBack()
        return true
    }

    fun forward(): Boolean {
        if (!webView.canGoForward()) return false
        webView.goForward()
        return true
    }

    fun canBack(): Boolean = webView.canGoBack()

    fun canForward(): Boolean = webView.canGoForward()
}
