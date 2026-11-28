package com.azer.browser

object AzerWebViewClientFactory53 {

    fun create(
        bridge: AzerWebViewEventBridge53
    ): AzerWebViewClient52 {

        return AzerWebViewClient52(
            onStarted = { bridge.pageStarted(it) },
            onFinished = { bridge.pageFinished(it) },
            onError = { url, error ->
                bridge.pageError(url, error)
            }
        )
    }
}
