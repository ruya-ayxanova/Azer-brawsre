package com.azer.browser

class AzerBrowserDownloadSqliteCleanup95(
    private val repository: AzerBrowserDownloadPersistenceRepository94
) {

    fun removeCompletedOlderThan(
        timestamp: Long
    ): Int {

        val oldRecords = repository.getAll().filter {
            it.status == AzerBrowserUnifiedDownloadStatus80.COMPLETED &&
                it.updatedAt < timestamp
        }

        oldRecords.forEach {
            repository.delete(it.id)
        }

        return oldRecords.size
    }

    fun clearHistory() {
        repository.clear()
    }
}
