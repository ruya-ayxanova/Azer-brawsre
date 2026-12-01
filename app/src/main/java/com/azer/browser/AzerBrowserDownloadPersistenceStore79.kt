package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadPersistenceStore79 {

    private val records =
        ConcurrentHashMap<String, AzerBrowserDownloadPersistentRecord79>()

    fun put(record: AzerBrowserDownloadPersistentRecord79) {
        records[record.id] = record
    }

    fun get(id: String): AzerBrowserDownloadPersistentRecord79? {
        return records[id]
    }

    fun remove(id: String): AzerBrowserDownloadPersistentRecord79? {
        return records.remove(id)
    }

    fun all(): List<AzerBrowserDownloadPersistentRecord79> {
        return records.values.sortedByDescending {
            it.updatedAt
        }
    }

    fun replaceAll(
        newRecords: List<AzerBrowserDownloadPersistentRecord79>
    ) {
        records.clear()

        newRecords.forEach {
            records[it.id] = it
        }
    }

    fun clear() {
        records.clear()
    }

    fun size(): Int = records.size
}
