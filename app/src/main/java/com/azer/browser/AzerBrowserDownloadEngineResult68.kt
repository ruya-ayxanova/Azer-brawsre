
package com.azer.browser

sealed class AzerBrowserDownloadEngineResult68 {

    data class Started(
        val systemDownloadId: Long,
        val fileName: String
    ) : AzerBrowserDownloadEngineResult68()

    data class Error(
        val message: String
    ) : AzerBrowserDownloadEngineResult68()
}
