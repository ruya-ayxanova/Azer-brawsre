package com.azer.browser

object AzerWebChromeFactory53 {

    fun create(
        bridge: AzerWebViewEventBridge53
    ): AzerWebChromeClient52 {

        return AzerWebChromeClient52(
            onProgress = { bridge.progressChanged(it) },
            onTitle = { bridge.titleChanged(it) }
        )
    }
}
