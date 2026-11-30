
package com.azer.browser

class AzerBrowserDownloadUpdater67(
    private val store: AzerBrowserDownloadStore67
) {

    fun updateProgress(
        id: String,
        downloadedBytes: Long,
        totalBytes: Long
    ): Boolean {
        val old = store.getById(id) ?: return false

        if (old.status != AzerBrowserDownloadStatus67.DOWNLOADING) {
            return false
        }

        if (downloadedBytes < 0) return false
        if (totalBytes < -1) return false

        val safeDownloaded = if (totalBytes > 0) {
            downloadedBytes.coerceAtMost(totalBytes)
        } else {
            downloadedBytes
        }

        val updated = old.copy(
            downloadedBytes = safeDownloaded,
            totalBytes = totalBytes,
            updatedAt = System.currentTimeMillis()
        )

        store.update(updated)
        return true
    }

    fun setStatus(
        id: String,
        status: AzerBrowserDownloadStatus67,
        error: String? = null
    ): Boolean {
        val old = store.getById(id) ?: return false

        val updated = old.copy(
            status = status,
            errorMessage = error,
            updatedAt = System.currentTimeMillis()
        )

        store.update(updated)
        return true
    }
}
