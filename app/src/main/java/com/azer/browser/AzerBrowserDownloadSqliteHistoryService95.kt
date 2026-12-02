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
    val removable = history.all().filter {
        it.status != AzerBrowserUnifiedDownloadStatus80.RUNNING.name &&
        it.status != AzerBrowserUnifiedDownloadStatus80.QUEUED.name
    }

    removable.forEach {
        history.delete(it.id)
    }

    return removable.size
    }

    fun removeCompletedOlderThan(timestamp: Long): Int {
        return cleanup.removeCompletedOlderThan(timestamp)
    }
}
