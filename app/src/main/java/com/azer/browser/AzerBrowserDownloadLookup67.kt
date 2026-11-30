
package com.azer.browser

class AzerBrowserDownloadLookup67(
    private val store: AzerBrowserDownloadStore67
) {
    fun get(id: String): AzerBrowserDownloadItem67? {
        return store.getById(id)
    }

    fun all(): List<AzerBrowserDownloadItem67> {
        return store.getAll()
    }

    fun active(): List<AzerBrowserDownloadItem67> {
        return store.getAll().filter {
            it.status == AzerBrowserDownloadStatus67.DOWNLOADING ||
                    it.status == AzerBrowserDownloadStatus67.QUEUED
        }
    }

    fun completed(): List<AzerBrowserDownloadItem67> {
        return store.getAll().filter {
            it.status == AzerBrowserDownloadStatus67.COMPLETED
        }
    }

    fun failed(): List<AzerBrowserDownloadItem67> {
        return store.getAll().filter {
            it.status == AzerBrowserDownloadStatus67.FAILED
        }
    }
}
