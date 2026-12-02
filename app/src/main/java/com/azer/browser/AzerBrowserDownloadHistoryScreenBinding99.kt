
package com.azer.browser

class AzerBrowserDownloadHistoryScreenBinding99(
    private val screen: AzerBrowserDownloadHistoryScreen98,
    private val coordinator: AzerBrowserDownloadHistoryScreenCoordinator99
) {

    fun start() {
        coordinator.load()
    }

    fun renderCurrent() {
        screen.render(coordinator.currentState())
    }
}
