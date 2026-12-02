package com.azer.browser

object AzerBrowserDownloadUiEmptyStateMapper96 {

    fun map(
        items: List<AzerBrowserDownloadUiItem96>,
        loading: Boolean
    ): AzerBrowserDownloadUiEmptyState96 {

        return AzerBrowserDownloadUiEmptyState96(
            visible = items.isEmpty() && !loading,
            message = if (loading) {
                "Loading downloads..."
            } else {
                "No downloads yet"
            }
        )
    }
}
