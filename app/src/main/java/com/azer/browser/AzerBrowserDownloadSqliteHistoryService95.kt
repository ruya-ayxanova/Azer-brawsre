package com.azer.browser

class AzerBrowserDownloadSqliteHistoryService95(
    private val history: AzerBrowserDownloadHistoryRepository94,
    private val cleanup: AzerBrowserDownloadSqliteCleanup95
) {

    fun getAll(): List<AzerBrowserDownloadHistoryEntry94> {
        return history.all()
    }

    fun find(id: String): AzerBrowserDownloadHistoryEntry94? {
        return history.find(id)
    }

    fun delete(id: String): Boolean {
        return history.delete(id)
    }

    fun clear(): Int {
        val count = history.count()
        cleanup.clearHistory()
        return count
    }

    fun removeCompletedOlderThan(timestamp: Long): Int {
        return cleanup.removeCompletedOlderThan(timestamp)
    }
}
