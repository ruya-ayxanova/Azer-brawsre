package com.azer.browser

sealed class AzerBrowserUnifiedDownloadEvent80 {

    data class Added(
        val record: AzerBrowserUnifiedDownloadRecord80
    ) : AzerBrowserUnifiedDownloadEvent80()

    data class Updated(
        val record: AzerBrowserUnifiedDownloadRecord80
    ) : AzerBrowserUnifiedDownloadEvent80()

    data class Finished(
        val record: AzerBrowserUnifiedDownloadRecord80
    ) : AzerBrowserUnifiedDownloadEvent80()

    data class Error(
        val id: String,
        val message: String
    ) : AzerBrowserUnifiedDownloadEvent80()

    data class Removed(
        val id: String
    ) : AzerBrowserUnifiedDownloadEvent80()
}
