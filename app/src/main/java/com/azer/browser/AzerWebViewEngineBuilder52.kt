package com.azer.browser

import android.content.Context
import android.webkit.WebView

class AzerWebViewEngineBuilder52(
    private val context: Context
) {

    private var javaScriptEnabled = true
    private var domStorageEnabled = true
    private var zoomEnabled = true

    fun javaScript(enabled: Boolean): AzerWebViewEngineBuilder52 {
        javaScriptEnabled = enabled
        return this
    }

    fun domStorage(enabled: Boolean): AzerWebViewEngineBuilder52 {
        domStorageEnabled = enabled
        return this
    }

    fun zoom(enabled: Boolean): AzerWebViewEngineBuilder52 {
        zoomEnabled = enabled
        return this
    }

    fun build(): WebView {
        val webView = WebView(context)
        val settings = webView.settings

        settings.javaScriptEnabled = javaScriptEnabled
        settings.domStorageEnabled = domStorageEnabled
        settings.setSupportZoom(zoomEnabled)
        settings.builtInZoomControls = zoomEnabled
        settings.displayZoomControls = false

        settings.allowFileAccess = false
        settings.allowContentAccess = true

        return webView
    }
}
