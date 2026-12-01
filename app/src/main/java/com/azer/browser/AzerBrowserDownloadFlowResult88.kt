package com.azer.browser

sealed class AzerBrowserDownloadFlowResult88 {

    object Completed :
        AzerBrowserDownloadFlowResult88()

    data class Failed(
        val message: String
    ) : AzerBrowserDownloadFlowResult88()

    object Cancelled :
        AzerBrowserDownloadFlowResult88()
}
