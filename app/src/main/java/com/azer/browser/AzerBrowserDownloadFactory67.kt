
package com.azer.browser

import java.util.UUID

object AzerBrowserDownloadFactory67 {

    fun create(
        url: String,
        fileName: String,
        mimeType: String?,
        totalBytes: Long = -1
    ): AzerBrowserDownloadItem67 {

        val now = System.currentTimeMillis()

        return AzerBrowserDownloadItem67(
            id = UUID.randomUUID().toString(),
            url = url,
            fileName = fileName,
            mimeType = mimeType,
            totalBytes = totalBytes,
            downloadedBytes = 0,
            status = AzerBrowserDownloadStatus67.QUEUED,
            createdAt = now,
            updatedAt = now
        )
    }
}
