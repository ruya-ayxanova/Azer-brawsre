package com.azer.browser

data class AzerBrowserDownloadSqliteBundle95(
    val provider: AzerBrowserDownloadSqlitePersistenceProvider95,
    val history: AzerBrowserDownloadHistoryRepository94,
    val recovery: AzerBrowserDownloadRecoveryManager94,
    val observer: AzerBrowserDownloadPersistenceObserver94,
    val registration: AzerBrowserDownloadPersistenceEventRegistration94,
    val service: AzerBrowserDownloadPersistenceService94
)
