package com.azer.browser

class AzerBrowserDownloadPersistenceBundleFactory94 {

    fun create(
        eventBus: AzerBrowserUnifiedDownloadEventBus80,
        store: AzerBrowserDownloadPersistenceStore94
    ): AzerBrowserDownloadPersistenceBundle94 {

        val repository =
            AzerBrowserDownloadPersistenceFactory94().create(store)

        val history =
            AzerBrowserDownloadHistoryFactory94().create(repository)

        val recovery =
            AzerBrowserDownloadRecoveryManager94(repository)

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

        return AzerBrowserDownloadPersistenceBundle94(
            repository = repository,
            history = history,
            recovery = recovery,
            observer = observer,
            registration = registration,
            service = service
        )
    }
}
