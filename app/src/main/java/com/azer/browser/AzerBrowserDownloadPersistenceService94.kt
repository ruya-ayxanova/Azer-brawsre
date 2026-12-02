package com.azer.browser

class AzerBrowserDownloadPersistenceService94(
    private val repository: AzerBrowserDownloadPersistenceRepository94,
    private val history: AzerBrowserDownloadHistoryRepository94,
    private val recovery: AzerBrowserDownloadRecoveryManager94
) {

    fun save(record: AzerBrowserUnifiedDownloadRecord80) {
        repository.save(record)
    }

    fun get(id: String): AzerBrowserUnifiedDownloadRecord80? {
        return repository.get(id)
    }

    fun history(): List<AzerBrowserDownloadHistoryEntry94> {
        return history.all()
    }

    fun recover(): AzerBrowserDownloadRecoveryResult94 {
        return recovery.recover()
    }

    fun delete(id: String): Boolean {
        return repository.delete(id)
    }
}
