
package com.azer.browser

import android.content.Context

object AzerBrowserDownloadHistoryScreenHostFactory100 {

    fun create(
        context: Context,
        source: AzerBrowserDownloadHistoryDataSource99,
        onStateChanged: (AzerBrowserDownloadHistoryScreenState98) -> Unit
    ): AzerBrowserDownloadHistoryScreenHost100 {

        val launcher = AzerBrowserDownloadHistoryScreenLauncher100(
            context = context,
            source = source,
            onStateChanged = onStateChanged
        )

        return AzerBrowserDownloadHistoryScreenHost100(
            context = context,
            launcher = launcher
        )
    }
}
