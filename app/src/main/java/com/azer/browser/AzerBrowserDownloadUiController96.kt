package com.azer.browser

class AzerBrowserDownloadUiController96(
    private val viewModel: AzerBrowserDownloadUiViewModel96
) {

    fun open(): AzerBrowserDownloadUiState96 {
        viewModel.load()
        return viewModel.currentState()
    }

    fun search(query: String): List<AzerBrowserDownloadUiItem96> {
        viewModel.search(query)
        return viewModel.visibleItems()
    }

    fun delete(id: String): Boolean {
        return viewModel.delete(id)
    }

    fun refresh(): List<AzerBrowserDownloadUiItem96> {
        viewModel.load()
        return viewModel.visibleItems()
    }
}
