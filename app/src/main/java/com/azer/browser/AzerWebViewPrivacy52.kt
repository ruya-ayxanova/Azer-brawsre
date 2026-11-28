package com.azer.browser

import android.webkit.WebView

object AzerWebViewPrivacy52 {

    fun applyBasicPrivacy(webView: WebView) {
        val settings = webView.settings

        settings.saveFormData = false
        settings.allowFileAccess = false
        settings.allowContentAccess = true

        webView.clearFormData()
    }

    fun clearBrowsingData(webView: WebView) {
        webView.stopLoading()
        webView.clearHistory()
        webView.clearCache(true)
        webView.clearFormData()
    }
}
