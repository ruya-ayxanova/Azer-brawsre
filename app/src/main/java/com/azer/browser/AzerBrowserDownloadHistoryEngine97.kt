
package com.azer.browser

class AzerBrowserDownloadHistoryEngine97 {

    fun process(
        items: List<AzerBrowserDownloadUiItem96>,
        query: AzerBrowserDownloadHistoryQuery97
    ): AzerBrowserDownloadHistoryResult97 {
        return AzerBrowserDownloadHistoryProcessor97.process(
            source = items,
            originalQuery = query
        )
    }

    fun summarize(
        items: List<AzerBrowserDownloadUiItem96>
    ): AzerBrowserDownloadHistorySummary97 {
        return AzerBrowserDownloadHistorySummaryFactory97.create(items)
    }

    fun validateBulkAction(
        request: AzerBrowserDownloadBulkActionRequest97
    ): Boolean {
        return AzerBrowserDownloadBulkActionValidator97.validate(request)
    }
}
