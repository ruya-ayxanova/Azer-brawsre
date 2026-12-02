package com.azer.browser

class AzerBrowserDownloadPersistenceRepository94(
    private val store: AzerBrowserDownloadPersistenceStore94
) {

    fun save(record: AzerBrowserUnifiedDownloadRecord80) {
        store.save(
            AzerBrowserDownloadRecordMapper94.fromRecord(record)
        )
    }

    fun get(id: String): AzerBrowserUnifiedDownloadRecord80? {
        return store.get(id)?.let {
            AzerBrowserDownloadRecordMapper94.toRecord(it)
        }
    }

    fun getAll(): List<AzerBrowserUnifiedDownloadRecord80> {
        return store.getAll().mapNotNull {
            AzerBrowserDownloadRecordMapper94.toRecord(it)
        }
    }

    fun delete(id: String): Boolean {
        return store.delete(id)
    }

    fun clear() {
        store.clear()
    }

    fun count(): Int {
        return store.count()
    }
}
