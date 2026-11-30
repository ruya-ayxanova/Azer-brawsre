
package com.azer.browser

import android.content.Context

class AzerBrowserDownloadEngineIntegration68(
    context: Context
) {

    private val engine =
        AzerBrowserDownloadEngineFactory68.create(context)

    private val idStore =
        AzerBrowserPersistentDownloadIdStore68(context)

    private val coordinator =
        AzerBrowserDownloadEngineCoordinator68(
            engine,
            idStore
        )

    private val controller =
        AzerBrowserDownloadEngineController68(coordinator)

    fun start(
        browserId: String,
        url: String,
        fileName: String,
        mimeType: String? = null
    ): AzerBrowserDownloadEngineResult68 {
        return controller.download(
            browserId,
            url,
            fileName,
            mimeType
        )
    }

    fun cancel(browserId: String): Boolean {
        return controller.cancel(browserId)
    }

    fun query(
        browserId: String
    ): AzerBrowserDownloadEngineInfo68? {
        return controller.status(browserId)
    }

    fun mappings(): List<AzerBrowserDownloadIdMapping68> {
        return controller.allMappings()
    }
}
