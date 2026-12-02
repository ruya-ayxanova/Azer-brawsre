package com.azer.browser

class AzerBrowserDownloadSqliteHealthChecker95(
    private val store: AzerBrowserDownloadPersistenceStore94
) {

    fun check(): AzerBrowserDownloadSqliteHealth95 {
        return try {
            AzerBrowserDownloadSqliteHealth95(
                available = true,
                recordCount = store.count()
            )
        } catch (exception: Exception) {
            AzerBrowserDownloadSqliteHealth95(
                available = false,
                recordCount = 0,
                error = exception.message
            )
        }
    }
}
