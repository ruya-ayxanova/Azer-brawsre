package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadEngineBindingStore89 {

    private val records =
        ConcurrentHashMap<String, AzerBrowserDownloadEngineBindingRecord89>()

    fun put(record: AzerBrowserDownloadEngineBindingRecord89) {
        records[record.id] = record
    }

    fun get(id: String): AzerBrowserDownloadEngineBindingRecord89? {
        return records[id]
    }

    fun update(
        id: String,
        transform: (AzerBrowserDownloadEngineBindingRecord89) ->
            AzerBrowserDownloadEngineBindingRecord89
    ): AzerBrowserDownloadEngineBindingRecord89? {
        return records.computeIfPresent(id) { _, old ->
            transform(old)
        }
    }

    fun remove(id: String): AzerBrowserDownloadEngineBindingRecord89? {
        return records.remove(id)
    }

    fun all(): List<AzerBrowserDownloadEngineBindingRecord89> {
        return records.values.toList()
    }

    fun clear() {
        records.clear()
    }
}
