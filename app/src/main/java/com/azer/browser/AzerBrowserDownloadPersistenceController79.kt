package com.azer.browser

class AzerBrowserDownloadPersistenceController79(
    private val store: AzerBrowserDownloadPersistenceStore79,
    private val repository: AzerBrowserDownloadPersistenceRepository79,
    private val filter: AzerBrowserDownloadPersistenceFilter79,
    private val restorer: AzerBrowserDownloadPersistenceRestorer79
) {

    fun saveAll(): AzerBrowserDownloadPersistenceResult79 {

        val records = filter.filter(store.all())

        return repository.save(records)
    }

    fun restore(): AzerBrowserDownloadPersistentSnapshot79 {

        val snapshot = restorer.restore()

        store.replaceAll(snapshot.records)

        return snapshot
    }

    fun add(record: AzerBrowserDownloadPersistentRecord79) {
        store.put(record)
    }

    fun update(
        record: AzerBrowserDownloadPersistentRecord79
    ) {
        store.put(
            record.copy(
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    fun remove(id: String) {
        store.remove(id)
    }

    fun get(id: String): AzerBrowserDownloadPersistentRecord79? {
        return store.get(id)
    }

    fun all(): List<AzerBrowserDownloadPersistentRecord79> {
        return store.all()
    }

    fun clear() {
        store.clear()
    }
}
