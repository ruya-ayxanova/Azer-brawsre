package com.azer.browser

object AzerBrowserDownloadLiveSearchMatcher72 {

    fun matches(
        query: String,
        fileName: String?,
        url: String?,
        caseSensitive: Boolean = false,
        searchFileName: Boolean = true,
        searchUrl: Boolean = true
    ): Boolean {

        if (query.isBlank()) return true

        val needle = if (caseSensitive) {
            query.trim()
        } else {
            query.trim().lowercase()
        }

        val name = if (caseSensitive) {
            fileName.orEmpty()
        } else {
            fileName.orEmpty().lowercase()
        }

        val address = if (caseSensitive) {
            url.orEmpty()
        } else {
            url.orEmpty().lowercase()
        }

        return (searchFileName && name.contains(needle)) ||
                (searchUrl && address.contains(needle))
    }
}
