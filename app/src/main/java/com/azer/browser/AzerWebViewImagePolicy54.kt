package com.azer.browser

import android.webkit.WebView

object AzerWebViewImagePolicy54 {

    fun enable(webView: WebView) {
        webView.settings.loadsImagesAutomatically = true
    }

    fun disable(webView: WebView) {
        webView.settings.loadsImagesAutomatically = false
    }

    fun isEnabled(webView: WebView): Boolean {
        return webView.settings.loadsImagesAutomatically
    }
}
