
package com.azer.browser

import android.content.Context

class AzerBrowserDownloadEngineFacade68(context: Context) {

    private val integration =
        AzerBrowserDownloadEngineIntegration68(context)

    fun download(
        browserId: String,
        url: String,
        fileName: String,
        mimeType: String? = null
    ): AzerBrowserDownloadEngineResult68 {
        return integration.start(
            browserId,
            url,
            fileName,
            mimeType
        )
    }

    fun cancel(browserId: String): Boolean {
        return integration.cancel(browserId)
    }

    fun status(
        browserId: String
    ): AzerBrowserDownloadEngineInfo68? {
        return integration.query(browserId)
    }

    fun allDownloads(): List<AzerBrowserDownloadIdMapping68> {
        return integration.mappings()
    }
}
