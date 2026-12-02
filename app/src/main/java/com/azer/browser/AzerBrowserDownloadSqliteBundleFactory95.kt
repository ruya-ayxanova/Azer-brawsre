package com.azer.browser

import android.content.Context

class AzerBrowserDownloadSqliteBundleFactory95 {

    fun create(
        context: Context,
        eventBus: AzerBrowserUnifiedDownloadEventBus80
    ): AzerBrowserDownloadSqliteBundle95 {

        val provider =
            AzerBrowserDownloadSqlitePersistenceProvider95(context)

        val repository = provider.repository

        val history =
            AzerBrowserDownloadSqliteHistoryFactory95()
                .create(repository)

        val recovery =
            AzerBrowserDownloadSqliteRecoveryFactory95()
                .create(repository)

        val observer =
            AzerBrowserDownloadPersistenceObserver94(repository)

        val registration =
            AzerBrowserDownloadPersistenceEventRegistration94(
                eventBus,
                observer
            )

        val service =
            AzerBrowserDownloadPersistenceService94(
                repository,
                history,
                recovery
            )

        return AzerBrowserDownloadSqliteBundle95(
            provider = provider,
            history = history,
            recovery = recovery,
            observer = observer,
            registration = registration,
            service = service
        )
    }
}
