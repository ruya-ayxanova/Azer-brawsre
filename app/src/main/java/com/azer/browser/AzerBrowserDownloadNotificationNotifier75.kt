package com.azer.browser

class AzerBrowserDownloadNotificationNotifier75(
    private val publisher: AzerBrowserDownloadNotificationPublisher75,
    private val config: AzerBrowserDownloadNotificationConfig75,
    private val events: AzerBrowserDownloadNotificationEventBus75
) {

    fun notifyCompleted(
        record: AzerBrowserDownloadRecord73
    ) {
        if (!config.showCompleted) return

        notify(
            record,
            AzerBrowserDownloadNotificationType75.COMPLETED
        )
    }

    fun notifyFailed(
        record: AzerBrowserDownloadRecord73
    ) {
        if (!config.showFailed) return

        notify(
            record,
            AzerBrowserDownloadNotificationType75.FAILED
        )
    }

    private fun notify(
        record: AzerBrowserDownloadRecord73,
        type: AzerBrowserDownloadNotificationType75
    ) {
        val item = AzerBrowserDownloadNotificationItem75(
            downloadId = record.id,
            fileName = record.fileName,
            type = type,
            message =
                AzerBrowserDownloadNotificationText75.message(
                    record.fileName,
                    type
                )
        )

        val sent = publisher.publish(item)

        when {
            sent -> events.publish(
                AzerBrowserDownloadNotificationEvent75.Sent(item)
            )

            !AzerBrowserDownloadNotificationPermission75
                .isGrantedForPublisherCheck() -> Unit

            else -> events.publish(
                AzerBrowserDownloadNotificationEvent75.SendFailed(
                    record.id
                )
            )
        }
    }
}
