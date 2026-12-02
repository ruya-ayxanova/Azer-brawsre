package com.azer.browser

class AzerBrowserDownloadSqliteManager95(
    private val bundle: AzerBrowserDownloadSqliteBundle95
) {

    private val cleanup =
        AzerBrowserDownloadSqliteCleanup95(
            bundle.provider.repository
        )

    private val historyService =
        AzerBrowserDownloadSqliteHistoryService95(
            bundle.history,
            cleanup
        )

    private val startup =
        AzerBrowserDownloadSqliteStartup95(bundle)

    fun start(): AzerBrowserDownloadRecoveryResult94 {
        return startup.start()
    }

    fun stop(): Boolean {
        return startup.stop()
    }

    fun history(): List<AzerBrowserDownloadHistoryEntry94> {
        return historyService.getAll()
    }

    fun find(id: String): AzerBrowserDownloadHistoryEntry94? {
        return historyService.find(id)
    }

    fun delete(id: String): Boolean {
        return historyService.delete(id)
    }

    fun clearHistory(): Int {
        return historyService.clear()
    }

    fun health(): AzerBrowserDownloadSqliteHealth95 {
        return AzerBrowserDownloadSqliteHealthChecker95(
            bundle.provider.store
        ).check()
    }

    fun close() {
        startup.close()
    }
}
