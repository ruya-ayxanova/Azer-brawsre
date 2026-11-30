
package com.azer.browser

class AzerBrowserDownloadController67(
    private val store: AzerBrowserDownloadStore67,
    private val updater: AzerBrowserDownloadUpdater67,
    private val events: AzerBrowserDownloadEventBus67
) {

    fun create(
        url: String,
        fileName: String,
        mimeType: String?,
        totalBytes: Long = -1
    ): AzerBrowserDownloadItem67? {
        val item = AzerBrowserDownloadFactory67.create(
            url,
            fileName,
            mimeType,
            totalBytes
        )

        if (!AzerBrowserDownloadValidator67.isValid(item)) {
            return null
        }

        store.insert(item)
        events.emit(AzerBrowserDownloadEvent67.Added(item))
        return item
    }

    fun start(id: String): Boolean {
        val item = store.getById(id) ?: return false

        if (item.status != AzerBrowserDownloadStatus67.QUEUED &&
            item.status != AzerBrowserDownloadStatus67.PAUSED) {
            return false
        }

        val success = updater.setStatus(
            id,
            AzerBrowserDownloadStatus67.DOWNLOADING
        )

        if (success) {
            events.emit(
                AzerBrowserDownloadEvent67.StatusChanged(
                    id,
                    AzerBrowserDownloadStatus67.DOWNLOADING
                )
            )
        }

        return success
    }

    fun pause(id: String): Boolean {
        val item = store.getById(id) ?: return false
        if (!AzerBrowserDownloadPolicy67.canPause(item)) return false

        val success = updater.setStatus(
            id,
            AzerBrowserDownloadStatus67.PAUSED
        )

        if (success) {
            events.emit(
                AzerBrowserDownloadEvent67.StatusChanged(
                    id,
                    AzerBrowserDownloadStatus67.PAUSED
                )
            )
        }

        return success
    }

    fun complete(id: String, path: String): Boolean {
        val item = store.getById(id) ?: return false

        if (item.status != AzerBrowserDownloadStatus67.DOWNLOADING) {
            return false
        }

        val updated = item.copy(
            status = AzerBrowserDownloadStatus67.COMPLETED,
            localPath = path,
            updatedAt = System.currentTimeMillis()
        )

        store.update(updated)

        events.emit(
            AzerBrowserDownloadEvent67.StatusChanged(
                id,
                AzerBrowserDownloadStatus67.COMPLETED
            )
        )

        return true
    }

    fun fail(id: String, message: String): Boolean {
        val success = updater.setStatus(
            id,
            AzerBrowserDownloadStatus67.FAILED,
            message
        )

        if (success) {
            events.emit(
                AzerBrowserDownloadEvent67.Failed(id, message)
            )
        }

        return success
    }

    fun cancel(id: String): Boolean {
        val item = store.getById(id) ?: return false
        if (!AzerBrowserDownloadPolicy67.canCancel(item)) return false

        val success = updater.setStatus(
            id,
            AzerBrowserDownloadStatus67.CANCELLED
        )

        if (success) {
            events.emit(
                AzerBrowserDownloadEvent67.StatusChanged(
                    id,
                    AzerBrowserDownloadStatus67.CANCELLED
                )
            )
        }

        return success
    }

    fun delete(id: String): Boolean {
        val item = store.getById(id) ?: return false
        if (!AzerBrowserDownloadPolicy67.canDelete(item)) return false

        store.remove(id)
        events.emit(AzerBrowserDownloadEvent67.Removed(id))
        return true
    }
}
