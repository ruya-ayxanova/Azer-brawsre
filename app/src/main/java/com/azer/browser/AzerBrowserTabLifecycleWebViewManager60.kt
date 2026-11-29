package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabLifecycleWebViewManager60(
    private val registry: AzerBrowserTabWebViewRegistry56
) {

    fun getWebView(id: String): WebView? {
        return registry.get(id)
    }

    fun stop(id: String): Boolean {
        val webView = registry.get(id) ?: return false
        webView.stopLoading()
        return true
    }

    fun pause(id: String): Boolean {
        val webView = registry.get(id) ?: return false
        webView.onPause()
        return true
    }

    fun resume(id: String): Boolean {
        val webView = registry.get(id) ?: return false
        webView.onResume()
        return true
    }
}
