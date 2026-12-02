package com.azer.browser

import android.content.Context

class AzerBrowserDownloadSqliteRepositoryFactory95 {

    fun create(
        context: Context
    ): AzerBrowserDownloadPersistenceRepository94 {

        val store = AzerBrowserDownloadSqliteStoreFactory95()
            .create(context)

        return AzerBrowserDownloadPersistenceRepository94(store)
    }
}
