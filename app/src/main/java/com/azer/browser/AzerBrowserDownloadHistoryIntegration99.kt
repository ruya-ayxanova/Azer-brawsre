
package com.azer.browser

import android.content.Context

class AzerBrowserDownloadHistoryIntegration99(
    context: Context,
    source: AzerBrowserDownloadHistoryDataSource99,
    onStateChanged: (AzerBrowserDownloadHistoryScreenState98) -> Unit
) {

    private val stateStore =
        AzerBrowserDownloadHistoryMemoryStateStore99()

    lateinit var screen: AzerBrowserDownloadHistoryScreen98
        private set

    private val coordinator: AzerBrowserDownloadHistoryScreenCoordinator99

    init {
        coordinator =
            AzerBrowserDownloadHistoryCoordinatorFactory99.create(
                source = source,
                stateStore = stateStore,
                onStateChanged = { state ->
                    screen.render(state)
                    onStateChanged(state)
                }
            )

        screen = AzerBrowserDownloadHistoryScreenFactory98.create(
            context = context,
            actions = coordinator
        )
    }

    fun open() {
        coordinator.load()
    }

    fun refresh() {
        coordinator.onRefresh()
    }
}
