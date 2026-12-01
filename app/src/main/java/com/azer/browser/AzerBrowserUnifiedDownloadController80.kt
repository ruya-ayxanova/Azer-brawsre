package com.azer.browser

class AzerBrowserUnifiedDownloadController80(
    private val store: AzerBrowserUnifiedDownloadStore80,
    private val queue: AzerBrowserUnifiedDownloadQueue80,
    private val dispatcher: AzerBrowserUnifiedDownloadDispatcher80,
    private val eventBus: AzerBrowserUnifiedDownloadEventBus80
) {

    fun add(request: AzerBrowserUnifiedDownloadRequest80): AzerBrowserUnifiedDownloadRecord80 {

        val error = AzerBrowserUnifiedDownloadValidator80.validate(request)

        require(error == null) {
            error ?: "İndirme isteği geçersiz"
        }

        val record = AzerBrowserUnifiedDownloadRecord80(
            id = AzerBrowserUnifiedDownloadId80.create(),
            url = request.url,
            fileName = request.fileName,
            destinationPath = request.destinationPath,
            mimeType = request.mimeType,
            status = AzerBrowserUnifiedDownloadStatus80.QUEUED
        )

        store.put(record)
        queue.enqueue(record.id)

        eventBus.emit(
            AzerBrowserUnifiedDownloadEvent80.Added(record)
        )

        return record
    }

    fun get(id: String) = store.get(id)

    fun all() = store.all()

    fun active() = store.active()

    fun remove(id: String) {
        store.remove(id)
        queue.remove(id)

        eventBus.emit(
            AzerBrowserUnifiedDownloadEvent80.Removed(id)
        )
    }

    fun canStart() = dispatcher.canStart()
}
