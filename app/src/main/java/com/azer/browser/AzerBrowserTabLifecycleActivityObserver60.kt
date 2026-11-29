package com.azer.browser

class AzerBrowserTabLifecycleActivityObserver60(
    private val pauseManager: AzerBrowserTabLifecyclePauseManager60
) {

    fun onForeground(webView: android.webkit.WebView?) {
        pauseManager.resume(webView)
        pauseManager.resumeTimers(webView)
    }

    fun onBackground(webView: android.webkit.WebView?) {
        pauseManager.pause(webView)
    }
}
