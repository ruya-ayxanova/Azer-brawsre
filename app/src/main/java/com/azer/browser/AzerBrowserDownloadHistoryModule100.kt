
package com.azer.browser

import android.content.Context

class AzerBrowserDownloadHistoryModule100(
    context: Context,
    loadAction: () -> List<AzerBrowserDownloadUiItem96>,
    deleteAction: (String) -> Boolean,
    onStateChanged: (AzerBrowserDownloadHistoryScreenState98) -> Unit
) {

    val dataSource =
        AzerBrowserDownloadHistorySqliteConnection100.create(
            loadAction = loadAction,
            deleteAction = deleteAction
        )

    val screenLauncher =
        AzerBrowserDownloadHistoryScreenLauncher100(
            context = context,
            source = dataSource,
            onStateChanged = onStateChanged
        )

    fun open() {
        screenLauncher.launch()
    }

    fun refresh() {
        screenLauncher.refresh()
    }
}
