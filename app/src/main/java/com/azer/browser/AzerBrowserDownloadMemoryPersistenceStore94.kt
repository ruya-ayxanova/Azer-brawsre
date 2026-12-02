package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadMemoryPersistenceStore94 :
    AzerBrowserDownloadPersistenceStore94 {

    private val records =
        ConcurrentHashMap<String, AzerBrowserDownloadPersistentRecord94>()

    override fun save(record: AzerBrowserDownloadPersistentRecord94) {
        records[record.id] = record
    }

    override fun get(
        id: String
    ): AzerBrowserDownloadPersistentRecord94? {
        return records[id]
    }

    override fun getAll(): List<AzerBrowserDownloadPersistentRecord94> {
        return records.values.sortedByDescending { it.updatedAt }
    }

    override fun delete(id: String): Boolean {
        return records.remove(id) != null
    }

    override fun clear() {
        records.clear()
    }

    override fun count(): Int {
        return records.size
    }
    }
