
package com.azer.browser

class AzerBrowserDownloadFacade67(
    store: AzerBrowserDownloadStore67 =
        AzerBrowserMemoryDownloadStore67()
) {

    private val eventBus = AzerBrowserDownloadEventBus67()

    private val updater = AzerBrowserDownloadUpdater67(store)

    private val controller = AzerBrowserDownloadController67(
        store,
        updater,
        eventBus
    )

    private val lookup = AzerBrowserDownloadLookup67(store)

    private val manager = AzerBrowserDownloadManager67(
        store,
        controller,
        lookup
    )

    fun all() = manager.all()

    fun active() = manager.active()

    fun completed() = manager.completed()

    fun failed() = manager.failed()

    fun get(id: String) = manager.get(id)

    fun create(
        url: String,
        fileName: String,
        mimeType: String?,
        totalBytes: Long = -1
    ) = manager.create(url, fileName, mimeType, totalBytes)

    fun start(id: String) = manager.start(id)

    fun pause(id: String) = manager.pause(id)

    fun resume(id: String) = manager.start(id)

    fun cancel(id: String) = manager.cancel(id)

    fun complete(id: String, path: String) = manager.complete(id, path)

    fun fail(id: String, message: String) = manager.fail(id, message)

    fun delete(id: String) = manager.delete(id)

    fun statistics() = manager.statistics()

    fun subscribe(listener: (AzerBrowserDownloadEvent67) -> Unit) {
        eventBus.subscribe(listener)
    }

    fun unsubscribe(listener: (AzerBrowserDownloadEvent67) -> Unit) {
        eventBus.unsubscribe(listener)
    }
}
