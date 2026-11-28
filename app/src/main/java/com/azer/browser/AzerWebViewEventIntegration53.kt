package com.azer.browser

import android.webkit.WebView

class AzerWebViewEventIntegration53(
    private val webView: WebView
) {

    private val installer =
        AzerWebViewEventInstaller53()

    fun initialize() {
        installer.install(webView)
    }

    fun getCoordinator():
        AzerWebViewEventCoordinator53 {
        return installer.getCoordinator()
    }

    fun release() {
        installer.clear()
    }
}
