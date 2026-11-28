package com.azer.browser

import android.webkit.WebView

class AzerWebViewEventInstaller53 {

    private val coordinator =
        AzerWebViewEventCoordinator53()

    fun install(webView: WebView) {
        webView.webViewClient =
            AzerWebViewClientConnector53()
                .connect(coordinator)

        webView.webChromeClient =
            AzerWebChromeConnector53()
                .connect(coordinator)
    }

    fun getCoordinator(): AzerWebViewEventCoordinator53 {
        return coordinator
    }

    fun clear() {
        coordinator.clear()
    }
}
