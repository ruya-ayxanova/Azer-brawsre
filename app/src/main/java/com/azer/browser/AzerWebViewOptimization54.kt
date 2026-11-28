package com.azer.browser

import android.webkit.WebView

object AzerWebViewOptimization54 {

    fun apply(webView: WebView) {
        val settings = webView.settings

        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.loadsImagesAutomatically = true
        settings.useWideViewPort = true
        settings.loadWithOverviewMode = true

        settings.setSupportZoom(true)
        settings.builtInZoomControls = true
        settings.displayZoomControls = false

        settings.allowFileAccess = false
        settings.allowContentAccess = true
    }
}
