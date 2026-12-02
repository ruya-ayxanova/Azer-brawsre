
package com.azer.browser

sealed class AzerBrowserDownloadBackendRuntimeEvent91 {

    data class Connected(
        val activeTasks: Int
    ) : AzerBrowserDownloadBackendRuntimeEvent91()

    data class Progress(
        val progress: AzerBrowserDownloadBackendRuntimeProgress91
    ) : AzerBrowserDownloadBackendRuntimeEvent91()

    data class Completed(
        val id: String
    ) : AzerBrowserDownloadBackendRuntimeEvent91()

    data class Failed(
        val id: String,
        val message: String
    ) : AzerBrowserDownloadBackendRuntimeEvent91()

    data class Cancelled(
        val id: String
    ) : AzerBrowserDownloadBackendRuntimeEvent91()
}
