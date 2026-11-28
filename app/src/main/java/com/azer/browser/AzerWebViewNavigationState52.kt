package com.azer.browser

import android.webkit.WebView

data class AzerWebViewNavigationState52(
    val url: String?,
    val title: String?,
    val loading: Boolean,
    val progress: Int,
    val canGoBack: Boolean,
    val canGoForward: Boolean
) {

    companion object {
        fun from(webView: WebView): AzerWebViewNavigationState52 {
            return AzerWebViewNavigationState52(
                url = webView.url,
                title = webView.title,
                loading = webView.progress < 100,
                progress = webView.progress,
                canGoBack = webView.canGoBack(),
                canGoForward = webView.canGoForward()
            )
        }
    }
}
