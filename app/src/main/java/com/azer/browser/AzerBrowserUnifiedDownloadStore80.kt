package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserUnifiedDownloadStore80 {

    private val records =
        ConcurrentHashMap<String, AzerBrowserUnifiedDownloadRecord80>()

    fun put(record: AzerBrowserUnifiedDownloadRecord80) {
        records[record.id] = record
    }

    fun get(id: String): AzerBrowserUnifiedDownloadRecord80? {
        return records[id]
    }

    fun remove(id: String): AzerBrowserUnifiedDownloadRecord80? {
        return records.remove(id)
    }

    fun all(): List<AzerBrowserUnifiedDownloadRecord80> {
        return records.values.sortedByDescending { it.createdAt }
    }

    fun active(): List<AzerBrowserUnifiedDownloadRecord80> {
        return records.values.filter {
            it.status == AzerBrowserUnifiedDownloadStatus80.RUNNING ||
            it.status == AzerBrowserUnifiedDownloadStatus80.QUEUED ||
            it.status == AzerBrowserUnifiedDownloadStatus80.PAUSED
        }
    }

    fun clear() {
        records.clear()
    }

    fun size(): Int = records.size
}
