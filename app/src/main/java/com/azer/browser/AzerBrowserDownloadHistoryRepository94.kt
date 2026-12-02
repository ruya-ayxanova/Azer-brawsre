package com.azer.browser

class AzerBrowserDownloadHistoryRepository94(
    private val persistence: AzerBrowserDownloadPersistenceRepository94
) {

    fun all(): List<AzerBrowserDownloadHistoryEntry94> {
        return persistence.getAll().map {
            AzerBrowserDownloadHistoryMapper94.map(it)
        }
    }

    fun find(id: String): AzerBrowserDownloadHistoryEntry94? {
        return persistence.get(id)?.let {
            AzerBrowserDownloadHistoryMapper94.map(it)
        }
    }

    fun delete(id: String): Boolean {
        return persistence.delete(id)
    }

    fun clear() {
        persistence.clear()
    }

    fun count(): Int {
        return persistence.count()
    }
}
