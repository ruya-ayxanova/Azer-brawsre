package com.azer.browser

import android.os.Handler
import android.os.Looper

class AzerBrowserDownloadMonitorUiBridge74(
    private val liveUi: AzerBrowserDownloadLiveFacade72
) : AzerBrowserDownloadMonitorListener74 {

    private val mainHandler =
        Handler(Looper.getMainLooper())

    override fun onEvent(
        event: AzerBrowserDownloadMonitorEvent74
    ) {
        mainHandler.post {
            when (event) {

                is AzerBrowserDownloadMonitorEvent74.SnapshotUpdated -> {
                    liveUi.updateCounts(
                        total = event.snapshot.records.size,
                        visible = event.snapshot.records.size
                    )
                    liveUi.refreshFinished()
                }

                is AzerBrowserDownloadMonitorEvent74.ProgressChanged -> {
                    liveUi.changed(
                        changedIds = event.changes
                            .map { it.id }
                            .toSet()
                    )
                }

                is AzerBrowserDownloadMonitorEvent74.MonitorError -> {
                    liveUi.refreshFinished()
                }

                AzerBrowserDownloadMonitorEvent74.Started -> {
                    liveUi.refreshStarted()
                }

                AzerBrowserDownloadMonitorEvent74.Stopped -> {
                    liveUi.refreshFinished()
                }
            }
        }
    }
}
