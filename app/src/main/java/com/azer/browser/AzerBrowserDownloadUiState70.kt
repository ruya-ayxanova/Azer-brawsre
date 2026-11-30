package com.azer.browser

data class AzerBrowserDownloadUiState70(
    val items: List<AzerBrowserDownloadUiItem70> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null,
    val selectedId: Long? = null
) {
    val totalCount: Int
        get() = items.size

    val completedCount: Int
        get() = items.count { it.completed }

    val activeCount: Int
        get() = items.count {
            !it.completed && !it.failed
        }

    val failedCount: Int
        get() = items.count { it.failed }
}
