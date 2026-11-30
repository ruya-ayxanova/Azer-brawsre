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
            message = AzerBrowserDownloadNotificationText75.message(
                record.fileName,
                type
            )
        )

        if (publisher.publish(item)) {
            events.publish(
                AzerBrowserDownloadNotificationEvent75.Sent(item)
            )
        } else {
            events.publish(
                AzerBrowserDownloadNotificationEvent75.SendFailed(
                    record.id
                )
            )
        }
    }
}
