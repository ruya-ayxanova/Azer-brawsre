package com.azer.browser

object AzerBrowserDownloadRuntimeTaskAdapter81 {

    fun create(
        record: AzerBrowserUnifiedDownloadRecord80,
        request: AzerBrowserUnifiedDownloadRequest80
    ): AzerBrowserDownloadRuntimeTask81 {

        return AzerBrowserDownloadRuntimeTask81(
            id = record.id,
            request = request
        )
    }
}
