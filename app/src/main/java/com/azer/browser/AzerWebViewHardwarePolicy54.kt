package com.azer.browser

import android.view.View
import android.webkit.WebView

object AzerWebViewHardwarePolicy54 {

    fun enable(webView: WebView) {
        webView.setLayerType(
            View.LAYER_TYPE_HARDWARE,
            null
        )
    }

    fun disable(webView: WebView) {
        webView.setLayerType(
            View.LAYER_TYPE_SOFTWARE,
            null
        )
    }

    fun reset(webView: WebView) {
        webView.setLayerType(
            View.LAYER_TYPE_NONE,
            null
        )
    }
}
