
package com.azer.browser

import android.content.Context

object AzerBrowserDownloadHistoryIntegrationFactory100 {

    fun create(
        context: Context,
        source: AzerBrowserDownloadHistoryDataSource99,
        onStateChanged: (AzerBrowserDownloadHistoryScreenState98) -> Unit
    ): AzerBrowserDownloadHistoryIntegration99 {
        return AzerBrowserDownloadHistoryIntegration99(
            context = context,
            source = source,
            onStateChanged = onStateChanged
        )
    }
}
