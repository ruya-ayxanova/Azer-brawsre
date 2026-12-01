package com.azer.browser

class AzerBrowserDownloadPersistenceFilter79(
    private val config: AzerBrowserDownloadPersistenceConfig79
) {

    fun filter(
        records: List<AzerBrowserDownloadPersistentRecord79>
    ): List<AzerBrowserDownloadPersistentRecord79> {

        return records.filter { record ->

            when (record.status) {

                AzerBrowserDownloadPersistentStatus79.COMPLETED ->
                    config.keepCompleted

                AzerBrowserDownloadPersistentStatus79.CANCELLED ->
                    config.keepCancelled

                else -> true
            }
        }
    }
}
