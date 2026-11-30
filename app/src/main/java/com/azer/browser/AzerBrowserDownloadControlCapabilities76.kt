package com.azer.browser

data class AzerBrowserDownloadControlCapabilities76(
    val canPause: Boolean,
    val canResume: Boolean,
    val canCancel: Boolean
) {
    companion object {
        fun from(
            task: AzerBrowserDownloadControlTask76
        ): AzerBrowserDownloadControlCapabilities76 {

            val customEngine = task.systemDownloadId == null

            return AzerBrowserDownloadControlCapabilities76(
                canPause = customEngine &&
                        task.status == AzerBrowserDownloadControlStatus76.DOWNLOADING,

                canResume = customEngine &&
                        task.status == AzerBrowserDownloadControlStatus76.PAUSED &&
                        task.supportsResume,

                canCancel = task.status == AzerBrowserDownloadControlStatus76.QUEUED ||
                        task.status == AzerBrowserDownloadControlStatus76.DOWNLOADING ||
                        task.status == AzerBrowserDownloadControlStatus76.PAUSED
            )
        }
    }
}
