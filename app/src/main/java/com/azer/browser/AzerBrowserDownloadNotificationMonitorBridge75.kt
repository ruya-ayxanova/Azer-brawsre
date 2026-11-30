package com.azer.browser

class AzerBrowserDownloadNotificationMonitorBridge75(
    private val notifier: AzerBrowserDownloadNotificationNotifier75
) : AzerBrowserDownloadMonitorListener74 {

    private var initialized = false

    private var previous =
        emptyList<AzerBrowserDownloadRecord73>()

    @Synchronized
    override fun onEvent(
        event: AzerBrowserDownloadMonitorEvent74
    ) {
        if (event !is AzerBrowserDownloadMonitorEvent74.SnapshotUpdated) {
            return
        }

        val current = event.snapshot.records

        if (!initialized) {
            previous = current
            initialized = true
            return
        }

        val changes =
            AzerBrowserDownloadNotificationDetector75.findChanges(
                previous,
                current
            )

        previous = current

        changes.forEach { record ->
            when (record.status) {
                AzerBrowserDownloadRecordStatus73.COMPLETED ->
                    notifier.notifyCompleted(record)

                AzerBrowserDownloadRecordStatus73.FAILED ->
                    notifier.notifyFailed(record)

                else -> Unit
            }
        }
    }

    @Synchronized
    fun reset() {
        initialized = false
        previous = emptyList()
    }
}
