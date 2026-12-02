package com.azer.browser

import android.content.Context

class AzerBrowserDownloadSqlitePersistenceProvider95(
    context: Context
) {

    private val helper =
        AzerBrowserDownloadDatabaseHelper95(context)

    val store: AzerBrowserDownloadSqlitePersistenceStore95 =
        AzerBrowserDownloadSqlitePersistenceStore95(helper)

    val repository =
        AzerBrowserDownloadPersistenceRepository94(store)

    fun close() {
        helper.close()
    }
}
