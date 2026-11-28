package com.azer.browser

data class AzerBrowserTabSnapshot55(
    val id: String,
    val url: String,
    val title: String,
    val isActive: Boolean,
    val isLoading: Boolean,
    val progress: Int
) {
    companion object {
        fun from(tab: AzerBrowserTab55): AzerBrowserTabSnapshot55 {
            return AzerBrowserTabSnapshot55(
                id = tab.id,
                url = tab.url,
                title = tab.title,
                isActive = tab.isActive,
                isLoading = tab.isLoading,
                progress = tab.progress
            )
        }
    }
}
