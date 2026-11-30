package com.azer.browser

import android.content.Context

object AzerBrowserDownloadMonitorFactory74 {

    fun create(
        context: Context,
        intervalMillis: Long = 1500L
    ): AzerBrowserDownloadProgressMonitor74 {

        val repository =
            AzerBrowserDownloadRecordRepository73(
                context.applicationContext
            )

        val query =
            AzerBrowserDownloadMonitorQuery74(repository)

        val config =
            AzerBrowserDownloadMonitorConfig74(
                intervalMillis = intervalMillis
            )

        return AzerBrowserDownloadProgressMonitor74(
            query = query,
            config = config
        )
    }
}
