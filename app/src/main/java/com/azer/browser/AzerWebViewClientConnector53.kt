package com.azer.browser

class AzerWebViewClientConnector53 {

    fun connect(
        coordinator: AzerWebViewEventCoordinator53
    ): AzerWebViewClient52 {

        return AzerWebViewClient52(
            onStarted = { coordinator.onStarted(it) },
            onFinished = { coordinator.onFinished(it) },
            onError = { url, message ->
                coordinator.onError(url, message)
            }
        )
    }
}
