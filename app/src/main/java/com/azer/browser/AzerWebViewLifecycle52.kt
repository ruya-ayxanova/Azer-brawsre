package com.azer.browser

import android.webkit.WebView

class AzerWebViewLifecycle52(
    private val webView: WebView
) {

    fun onResume() {
        webView.onResume()
        webView.resumeTimers()
    }

    fun onPause() {
        webView.onPause()
        webView.pauseTimers()
    }

    fun onDestroy() {
        webView.stopLoading()
        webView.removeAllViews()
        webView.destroy()
    }
}
