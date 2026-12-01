package com.azer.browser

class AzerBrowserDownloadPersistenceRecovery79 {

    fun recover(
        snapshot: AzerBrowserDownloadPersistentSnapshot79
    ): AzerBrowserDownloadPersistentSnapshot79 {

        val recovered = snapshot.records.map { record ->

            when (record.status) {

                AzerBrowserDownloadPersistentStatus79.DOWNLOADING ->
                    record.copy(
                        status =
                            AzerBrowserDownloadPersistentStatus79.INTERRUPTED,
                        updatedAt = System.currentTimeMillis()
                    )

                else -> record
            }
        }

        return snapshot.copy(
            records = recovered,
            savedAt = System.currentTimeMillis()
        )
    }
}
