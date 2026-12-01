package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadQueueCompletionStore83 {

    private val records =
        ConcurrentHashMap<String, AzerBrowserDownloadQueueCompletionRecord83>()

    fun put(record: AzerBrowserDownloadQueueCompletionRecord83) {
        records[record.id] = record
    }

    fun get(id: String) = records[id]

    fun remove(id: String) = records.remove(id)

    fun all(): List<AzerBrowserDownloadQueueCompletionRecord83> {
        return records.values.sortedByDescending { it.updatedAt }
    }

    fun active(): List<AzerBrowserDownloadQueueCompletionRecord83> {
        return records.values.filter {
            it.state == AzerBrowserDownloadQueueCompletionState83.ACTIVE
        }
    }

    fun clear() {
        records.clear()
    }
}
