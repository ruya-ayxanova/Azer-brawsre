package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabLifecycleResourceCleaner60 {

    fun clean(webView: WebView?) {
        webView ?: return

        webView.stopLoading()
        webView.onPause()
        webView.clearFocus()
        webView.removeAllViews()
        webView.destroy()
    }
}
