package com.azer.browser

data class AzerBrowserDownloadUiState96(
    val items: List<AzerBrowserDownloadUiItem96> = emptyList(),
    val loading: Boolean = false,
    val searchQuery: String = "",
    val error: String? = null
)
