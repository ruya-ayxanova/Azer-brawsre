
package com.azer.browser

sealed class AzerBrowserDownloadCommand67 {

    data class Pause(
        val id: String
    ) : AzerBrowserDownloadCommand67()

    data class Resume(
        val id: String
    ) : AzerBrowserDownloadCommand67()

    data class Cancel(
        val id: String
    ) : AzerBrowserDownloadCommand67()

    data class Delete(
        val id: String
    ) : AzerBrowserDownloadCommand67()
}
