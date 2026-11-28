package com.azer.browser

import android.content.Context
import android.webkit.WebView

class AzerBrowserTabWebViewFactory56(
    private val context: Context
) {
    fun create(): WebView {
        return WebView(context).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
        }
    }
}
