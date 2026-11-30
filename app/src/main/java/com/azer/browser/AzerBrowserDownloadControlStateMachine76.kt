package com.azer.browser

object AzerBrowserDownloadControlStateMachine76 {

    fun canPause(
        status: AzerBrowserDownloadControlStatus76
    ): Boolean {
        return status == AzerBrowserDownloadControlStatus76.DOWNLOADING
    }

    fun canResume(
        status: AzerBrowserDownloadControlStatus76
    ): Boolean {
        return status == AzerBrowserDownloadControlStatus76.PAUSED
    }

    fun canCancel(
        status: AzerBrowserDownloadControlStatus76
    ): Boolean {
        return status == AzerBrowserDownloadControlStatus76.QUEUED ||
                status == AzerBrowserDownloadControlStatus76.DOWNLOADING ||
                status == AzerBrowserDownloadControlStatus76.PAUSED
    }

    fun nextStatus(
        current: AzerBrowserDownloadControlStatus76,
        command: AzerBrowserDownloadControlType76
    ): AzerBrowserDownloadControlStatus76? {

        return when (command) {
            AzerBrowserDownloadControlType76.PAUSE ->
                if (canPause(current))
                    AzerBrowserDownloadControlStatus76.PAUSED
                else null

            AzerBrowserDownloadControlType76.RESUME ->
                if (canResume(current))
                    AzerBrowserDownloadControlStatus76.DOWNLOADING
                else null

            AzerBrowserDownloadControlType76.CANCEL ->
                if (canCancel(current))
                    AzerBrowserDownloadControlStatus76.CANCELLED
                else null
        }
    }
}
