
package com.azer.browser

class AzerBrowserDownloadManager67(
    private val store: AzerBrowserDownloadStore67,
    private val controller: AzerBrowserDownloadController67,
    private val lookup: AzerBrowserDownloadLookup67
) {

    fun all() = lookup.all()

    fun active() = lookup.active()

    fun completed() = lookup.completed()

    fun failed() = lookup.failed()

    fun get(id: String) = lookup.get(id)

    fun create(
        url: String,
        fileName: String,
        mimeType: String?,
        totalBytes: Long = -1
    ) = controller.create(url, fileName, mimeType, totalBytes)

    fun start(id: String) = controller.start(id)

    fun pause(id: String) = controller.pause(id)

    fun cancel(id: String) = controller.cancel(id)

    fun complete(id: String, path: String) = controller.complete(id, path)

    fun fail(id: String, message: String) = controller.fail(id, message)

    fun delete(id: String) = controller.delete(id)

    fun statistics(): AzerBrowserDownloadStatistics67 {
        return AzerBrowserDownloadStatisticsCalculator67.calculate(
            store.getAll()
        )
    }
}
