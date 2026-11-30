
package com.azer.browser

class AzerBrowserDownloadEngineCoordinator68(
    private val engine: AzerBrowserDownloadEngine68,
    private val idStore: AzerBrowserDownloadIdStore68
) {

    fun start(
        browserId: String,
        request: AzerBrowserDownloadRequest68
    ): AzerBrowserDownloadEngineResult68 {

        val result = engine.start(request)

        if (result is AzerBrowserDownloadEngineResult68.Started) {
            idStore.save(
                AzerBrowserDownloadIdMapping68(
                    browserId = browserId,
                    systemId = result.systemDownloadId,
                    fileName = result.fileName
                )
            )
        }

        return result
    }

    fun cancel(browserId: String): Boolean {
        val mapping = idStore.getByBrowserId(browserId)
            ?: return false

        val success = engine.cancel(mapping.systemId)

        if (success) {
            idStore.remove(browserId)
        }

        return success
    }

    fun query(browserId: String): AzerBrowserDownloadEngineInfo68? {
        val mapping = idStore.getByBrowserId(browserId)
            ?: return null

        return engine.query(mapping.systemId)
    }

    fun mappings(): List<AzerBrowserDownloadIdMapping68> {
        return idStore.getAll()
    }
}
