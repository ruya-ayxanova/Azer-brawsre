package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabWebViewLifecycle56 {

    fun resume(webView: WebView) {
        webView.onResume()
        webView.resumeTimers()
    }

    fun pause(webView: WebView) {
        webView.onPause()
    }

    fun stop(webView: WebView) {
        webView.stopLoading()
    }

    fun destroy(webView: WebView) {
        webView.stopLoading()
        webView.onPause()
        webView.removeAllViews()
        webView.destroy()
    }
}
