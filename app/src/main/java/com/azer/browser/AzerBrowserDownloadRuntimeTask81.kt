package com.azer.browser

import java.util.concurrent.atomic.AtomicBoolean

class AzerBrowserDownloadRuntimeTask81(
    val id: String,
    val request: AzerBrowserUnifiedDownloadRequest80
) {
    val cancelled = AtomicBoolean(false)
    val started = AtomicBoolean(false)

    @Volatile
    var state: AzerBrowserDownloadRuntimeState81 =
        AzerBrowserDownloadRuntimeState81.QUEUED

    @Volatile
    var downloadedBytes: Long = 0

    @Volatile
    var totalBytes: Long = -1

    @Volatile
    var error: String? = null
}
