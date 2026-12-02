package com.azer.browser

import android.content.Context

class AzerBrowserDownloadSqliteManagerFactory95 {

    fun create(
        context: Context,
        eventBus: AzerBrowserUnifiedDownloadEventBus80
    ): AzerBrowserDownloadSqliteManager95 {

        val bundle =
            AzerBrowserDownloadSqliteBundleFactory95()
                .create(context, eventBus)

        return AzerBrowserDownloadSqliteManager95(bundle)
    }
}
