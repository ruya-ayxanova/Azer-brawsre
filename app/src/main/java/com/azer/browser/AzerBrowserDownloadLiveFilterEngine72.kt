package com.azer.browser

object AzerBrowserDownloadLiveFilterEngine72 {

    fun matches(
        filter: AzerBrowserDownloadLiveFilter72,
        status: String
    ): Boolean {

        val normalized = status.trim().uppercase()

        return when (filter) {

            AzerBrowserDownloadLiveFilter72.ALL ->
                true

            AzerBrowserDownloadLiveFilter72.ACTIVE ->
                normalized in listOf(
                    "RUNNING",
                    "DOWNLOADING",
                    "ACTIVE"
                )

            AzerBrowserDownloadLiveFilter72.COMPLETED ->
                normalized in listOf(
                    "COMPLETED",
                    "SUCCESS",
                    "FINISHED"
                )

            AzerBrowserDownloadLiveFilter72.FAILED ->
                normalized in listOf(
                    "FAILED",
                    "ERROR"
                )

            AzerBrowserDownloadLiveFilter72.PAUSED ->
                normalized in listOf(
                    "PAUSED",
                    "STOPPED"
                )
        }
    }
}
