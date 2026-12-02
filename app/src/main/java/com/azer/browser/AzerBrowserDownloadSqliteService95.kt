package com.azer.browser

import android.content.Context

class AzerBrowserDownloadSqliteService95(
    context: Context,
    eventBus: AzerBrowserUnifiedDownloadEventBus80
) {

    private val manager =
        AzerBrowserDownloadSqliteManagerFactory95()
            .create(context, eventBus)

    fun start(): AzerBrowserDownloadRecoveryResult94 {
        return manager.start()
    }

    fun history(): List<AzerBrowserDownloadHistoryEntry94> {
        return manager.history()
    }

    fun find(id: String): AzerBrowserDownloadHistoryEntry94? {
        return manager.find(id)
    }

    fun delete(id: String): Boolean {
        return manager.delete(id)
    }

    fun clearHistory(): Int {
        return manager.clearHistory()
    }

    fun health(): AzerBrowserDownloadSqliteHealth95 {
        return manager.health()
    }

    fun stop(): Boolean {
        return manager.stop()
    }

    fun close() {
        manager.close()
    }
}
