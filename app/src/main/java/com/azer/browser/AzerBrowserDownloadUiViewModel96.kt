package com.azer.browser

class AzerBrowserDownloadUiViewModel96(
    private val repository: AzerBrowserDownloadUiRepository96
) {

    private var state = AzerBrowserDownloadUiState96()

    fun currentState(): AzerBrowserDownloadUiState96 {
        return state
    }

    fun load() {
        state = state.copy(loading = true, error = null)

        state = try {
            state.copy(
                items = repository.load(),
                loading = false
            )
        } catch (exception: Exception) {
            state.copy(
                loading = false,
                error = exception.message ?: "Downloads could not be loaded"
            )
        }
    }

    fun search(query: String) {
        state = state.copy(searchQuery = query)
    }

    fun visibleItems(): List<AzerBrowserDownloadUiItem96> {
        return AzerBrowserDownloadUiFilter96.filter(
            state.items,
            state.searchQuery
        )
    }

    fun delete(id: String): Boolean {
        val deleted = repository.delete(id)
        if (deleted) load()
        return deleted
    }
}
