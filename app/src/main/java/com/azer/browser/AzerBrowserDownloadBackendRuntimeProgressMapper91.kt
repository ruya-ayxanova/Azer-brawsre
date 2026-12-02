
package com.azer.browser

object AzerBrowserDownloadBackendRuntimeProgressMapper91 {

    fun map(
        id: String,
        downloadedBytes: Long,
        totalBytes: Long
    ): AzerBrowserDownloadBackendRuntimeProgress91 {

        return AzerBrowserDownloadBackendRuntimeProgress91(
            id = id,
            downloadedBytes = downloadedBytes.coerceAtLeast(0),
            totalBytes = totalBytes
        )
    }
}
