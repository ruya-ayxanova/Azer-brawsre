package com.azer.browser

class AzerBrowserDownloadUiFactory96 {

    fun create(
        history: AzerBrowserDownloadSqliteHistoryService95
    ): AzerBrowserDownloadUiController96 {

        val repository =
            AzerBrowserDownloadUiRepository96(history)

        val viewModel =
            AzerBrowserDownloadUiViewModel96(repository)

        return AzerBrowserDownloadUiController96(viewModel)
    }
}
