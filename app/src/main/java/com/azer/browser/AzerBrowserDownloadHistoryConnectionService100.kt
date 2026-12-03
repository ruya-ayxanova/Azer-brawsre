
package com.azer.browser

class AzerBrowserDownloadHistoryConnectionService100(
    private val source: AzerBrowserDownloadHistoryDataSource99,
    private val monitor: AzerBrowserDownloadHistoryConnectionMonitor100
) {

    fun load(): AzerBrowserDownloadHistoryConnectionResult100 {
        return try {
            val items = source.loadItems()

            if (!AzerBrowserDownloadHistoryConnectionValidator100.validate(items)) {
                monitor.failure("İndirme kayıtlarında geçersiz veya yinelenen kimlik var")

                return AzerBrowserDownloadHistoryConnectionResult100(
                    success = false,
                    error = "Geçersiz indirme kayıtları"
                )
            }

            monitor.success(items.size)

            AzerBrowserDownloadHistoryConnectionResult100(
                success = true,
                loadedCount = items.size
            )
        } catch (error: Exception) {
            val message =
                AzerBrowserDownloadHistoryScreenErrorHandler99.message(error)

            monitor.failure(message)

            AzerBrowserDownloadHistoryConnectionResult100(
                success = false,
                error = message
            )
        }
    }

    fun delete(id: String): Boolean {
        return try {
            source.deleteItem(id)
        } catch (error: Exception) {
            monitor.failure(
                AzerBrowserDownloadHistoryScreenErrorHandler99.message(error)
            )
            false
        }
    }

    fun connectionState(): AzerBrowserDownloadHistoryConnectionState100 {
        return monitor.snapshot()
    }
}
