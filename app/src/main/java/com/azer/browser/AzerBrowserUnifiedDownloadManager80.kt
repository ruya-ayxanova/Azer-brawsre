package com.azer.browser

class AzerBrowserUnifiedDownloadManager80(
    private val controller: AzerBrowserUnifiedDownloadController80,
    private val store: AzerBrowserUnifiedDownloadStore80,
    private val queue: AzerBrowserUnifiedDownloadQueue80,
    private val persistence: AzerBrowserUnifiedDownloadPersistence80?
) {

    fun create(
        request: AzerBrowserUnifiedDownloadRequest80
    ): AzerBrowserUnifiedDownloadRecord80 {
        return controller.add(request)
    }

    fun find(id: String): AzerBrowserUnifiedDownloadRecord80? {
        return store.get(id)
    }

    fun getAll(): List<AzerBrowserUnifiedDownloadRecord80> {
        return store.all()
    }

    fun getActive(): List<AzerBrowserUnifiedDownloadRecord80> {
        return store.active()
    }

    fun queuedIds(): List<String> {
        return queue.snapshot()
    }

    fun saveAll() {
        store.all().forEach { record ->
            persistence?.save(record)
        }
    }

    fun delete(id: String) {
        controller.remove(id)
        persistence?.delete(id)
    }

    fun count(): Int = store.size()
}
