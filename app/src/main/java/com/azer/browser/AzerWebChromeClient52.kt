package com.azer.browser

import android.webkit.WebChromeClient
import android.webkit.WebView

class AzerWebChromeClient52(
    private val onProgress: ((Int) -> Unit)? = null,
    private val onTitle: ((String) -> Unit)? = null
) : WebChromeClient() {

    override fun onProgressChanged(
        view: WebView,
        newProgress: Int
    ) {
        super.onProgressChanged(view, newProgress)
        onProgress?.invoke(newProgress)
    }

    override fun onReceivedTitle(
        view: WebView,
        title: String?
    ) {
        super.onReceivedTitle(view, title)
        onTitle?.invoke(title.orEmpty())
    }
}
