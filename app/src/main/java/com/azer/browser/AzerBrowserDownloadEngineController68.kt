
package com.azer.browser

class AzerBrowserDownloadEngineController68(
    private val coordinator: AzerBrowserDownloadEngineCoordinator68
) {

    fun download(
        browserId: String,
        url: String,
        fileName: String,
        mimeType: String? = null
    ): AzerBrowserDownloadEngineResult68 {

        val request = AzerBrowserDownloadRequest68(
            url = url,
            fileName = fileName,
            mimeType = mimeType
        )

        return coordinator.start(browserId, request)
    }

    fun cancel(browserId: String): Boolean {
        return coordinator.cancel(browserId)
    }

    fun status(
        browserId: String
    ): AzerBrowserDownloadEngineInfo68? {
        return coordinator.query(browserId)
    }

    fun allMappings(): List<AzerBrowserDownloadIdMapping68> {
        return coordinator.mappings()
    }
}
