package com.azer.browser

import android.content.Context

class AzerBrowserDownloadSqliteStoreFactory95 {

    fun create(
        context: Context
    ): AzerBrowserDownloadSqlitePersistenceStore95 {

        val helper = AzerBrowserDownloadDatabaseHelper95(context)

        return AzerBrowserDownloadSqlitePersistenceStore95(helper)
    }
}
