package com.azer.browser

sealed class AzerBrowserDownloadNotificationEvent75 {

    data class Sent(
        val item: AzerBrowserDownloadNotificationItem75
    ) : AzerBrowserDownloadNotificationEvent75()

    data class PermissionMissing(
        val downloadId: Long
    ) : AzerBrowserDownloadNotificationEvent75()

    data class SendFailed(
        val downloadId: Long
    ) : AzerBrowserDownloadNotificationEvent75()
}
