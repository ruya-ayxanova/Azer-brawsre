package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabWebViewHolder56(
    val tabId: String,
    val webView: WebView
) {
    var isReleased: Boolean = false
        private set

    fun release() {
        isReleased = true
    }
}
