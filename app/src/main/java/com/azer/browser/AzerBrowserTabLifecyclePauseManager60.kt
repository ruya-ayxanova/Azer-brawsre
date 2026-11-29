package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabLifecyclePauseManager60 {

    fun pause(webView: WebView?) {
        webView ?: return
        webView.onPause()
    }

    fun resume(webView: WebView?) {
        webView ?: return
        webView.onResume()
    }

    fun pauseTimers(webView: WebView?) {
        webView ?: return
        webView.pauseTimers()
    }

    fun resumeTimers(webView: WebView?) {
        webView ?: return
        webView.resumeTimers()
    }
}
