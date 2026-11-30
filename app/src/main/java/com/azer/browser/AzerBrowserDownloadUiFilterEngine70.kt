package com.azer.browser

class AzerBrowserDownloadUiFilterEngine70 {

    fun apply(
        items: List<AzerBrowserDownloadUiItem70>,
        filter: AzerBrowserDownloadUiFilter70
    ): List<AzerBrowserDownloadUiItem70> {

        return when (filter) {
            AzerBrowserDownloadUiFilter70.ALL ->
                items

            AzerBrowserDownloadUiFilter70.DOWNLOADING ->
                items.filter {
                    !it.completed && !it.failed
                }

            AzerBrowserDownloadUiFilter70.COMPLETED ->
                items.filter {
                    it.completed
                }

            AzerBrowserDownloadUiFilter70.FAILED ->
                items.filter {
                it.failed
                }
        }
    }
}
