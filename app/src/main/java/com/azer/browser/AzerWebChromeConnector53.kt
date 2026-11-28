package com.azer.browser

class AzerWebChromeConnector53 {

    fun connect(
        coordinator: AzerWebViewEventCoordinator53
    ): AzerWebChromeClient52 {

        return AzerWebChromeClient52(
            onProgress = { coordinator.onProgress(it) },
            onTitle = { coordinator.onTitle(it) }
        )
    }
}
