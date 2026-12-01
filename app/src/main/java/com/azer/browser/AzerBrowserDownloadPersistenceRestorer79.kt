package com.azer.browser

class AzerBrowserDownloadPersistenceRestorer79(
    private val repository: AzerBrowserDownloadPersistenceRepository79,
    private val recovery: AzerBrowserDownloadPersistenceRecovery79,
    private val validator: AzerBrowserDownloadPersistenceValidatorAdapter79
) {

    fun restore(): AzerBrowserDownloadPersistentSnapshot79 {

        val loaded = repository.load()
            ?: AzerBrowserDownloadPersistentSnapshot79(
                records = emptyList(),
                savedAt = System.currentTimeMillis()
            )

        val recovered = recovery.recover(loaded)

        val valid = validator.filterValid(
            recovered.records
        )

        return recovered.copy(records = valid)
    }
}
