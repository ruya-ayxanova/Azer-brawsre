
package com.azer.browser

import android.content.Context
import android.view.View

class AzerBrowserDownloadHistoryScreenLauncher100(
    context: Context,
    source: AzerBrowserDownloadHistoryDataSource99,
    onStateChanged: (AzerBrowserDownloadHistoryScreenState98) -> Unit
) {

    private val integration =
        AzerBrowserDownloadHistoryIntegrationFactory100.create(
            context = context,
            source = source,
            onStateChanged = onStateChanged
        )

    val view: View
        get() = integration.screen

    fun launch() {
        integration.open()
    }

    fun refresh() {
        integration.refresh()
    }
}
