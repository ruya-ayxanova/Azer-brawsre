package com.azer.browser

sealed class AzerBrowserDownloadMonitorEvent74 {

    data class SnapshotUpdated(
        val snapshot: AzerBrowserDownloadMonitorSnapshot74
    ) : AzerBrowserDownloadMonitorEvent74()

    data class ProgressChanged(
        val changes: List<AzerBrowserDownloadProgressChange74>
    ) : AzerBrowserDownloadMonitorEvent74()

    data class MonitorError(
        val message: String
    ) : AzerBrowserDownloadMonitorEvent74()

    object Started : AzerBrowserDownloadMonitorEvent74()

    object Stopped : AzerBrowserDownloadMonitorEvent74()
}
