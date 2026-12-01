package com.azer.browser

interface AzerBrowserUnifiedDownloadNotification80 {

    fun onStarted(record: AzerBrowserUnifiedDownloadRecord80)

    fun onProgress(
        record: AzerBrowserUnifiedDownloadRecord80,
        percent: Int
    )

    fun onCompleted(record: AzerBrowserUnifiedDownloadRecord80)

    fun onFailed(
        record: AzerBrowserUnifiedDownloadRecord80,
        message: String
    )

    fun onCancelled(record: AzerBrowserUnifiedDownloadRecord80)
}
