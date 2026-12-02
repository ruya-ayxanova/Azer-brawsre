package com.azer.browser

class AzerBrowserDownloadPersistenceManager94(
    private val bundle: AzerBrowserDownloadPersistenceBundle94
) {

    fun start(): Boolean {
        return bundle.registration.register()
    }

    fun stop(): Boolean {
        return bundle.registration.unregister()
    }

    fun recover(): AzerBrowserDownloadRecoveryResult94 {
        return bundle.service.recover()
    }

    fun history(): List<AzerBrowserDownloadHistoryEntry94> {
        return bundle.service.history()
    }

    fun save(record: AzerBrowserUnifiedDownloadRecord80) {
        bundle.service.save(record)
    }

    fun delete(id: String): Boolean {
        return bundle.service.delete(id)
    }
}
