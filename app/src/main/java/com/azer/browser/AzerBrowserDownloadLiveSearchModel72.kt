package com.azer.browser

data class AzerBrowserDownloadLiveSearchModel72(
    val query: String = "",
    val caseSensitive: Boolean = false,
    val searchFileName: Boolean = true,
    val searchUrl: Boolean = true
) {
    fun updateQuery(value: String): AzerBrowserDownloadLiveSearchModel72 {
        return copy(query = value.trim())
    }

    fun clear(): AzerBrowserDownloadLiveSearchModel72 {
        return copy(query = "")
    }

    fun isActive(): Boolean {
        return query.isNotBlank()
    }
}
