package com.azer.browser

class AzerBrowserDownloadPersistenceInitializer94(
    private val repository: AzerBrowserDownloadPersistenceRepository94
) {

    fun initialize(
        currentRecords: List<AzerBrowserUnifiedDownloadRecord80>
    ) {
        currentRecords.forEach { record ->
            repository.save(record)
        }
    }
}
