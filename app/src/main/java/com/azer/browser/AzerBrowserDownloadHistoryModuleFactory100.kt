
package com.azer.browser

import android.content.Context

object AzerBrowserDownloadHistoryModuleFactory100 {

    fun create(
        context: Context,
        loadAction: () -> List<AzerBrowserDownloadUiItem96>,
        deleteAction: (String) -> Boolean,
        onStateChanged: (AzerBrowserDownloadHistoryScreenState98) -> Unit
    ): AzerBrowserDownloadHistoryModule100 {
        return AzerBrowserDownloadHistoryModule100(
            context = context,
            loadAction = loadAction,
            deleteAction = deleteAction,
            onStateChanged = onStateChanged
        )
    }
}
