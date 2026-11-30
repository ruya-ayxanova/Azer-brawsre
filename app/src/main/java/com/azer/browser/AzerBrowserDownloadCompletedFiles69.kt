package com.azer.browser

class AzerBrowserDownloadCompletedFiles69 {

    fun get(
        items: List<AzerBrowserDownloadHistoryItem69>
    ): List<AzerBrowserDownloadHistoryItem69> {
        return items.filter {
            it.isCompleted
        }
    }

    fun images(
        items: List<AzerBrowserDownloadHistoryItem69>
    ) = get(items).filter {
        it.mimeType.startsWith("image/")
    }

    fun videos(
        items: List<AzerBrowserDownloadHistoryItem69>
    ) = get(items).filter {
        it.mimeType.startsWith("video/")
    }

    fun audio(
        items: List<AzerBrowserDownloadHistoryItem69>
    ) = get(items).filter {
        it.mimeType.startsWith("audio/")
    }

    fun documents(
        items: List<AzerBrowserDownloadHistoryItem69>
    ) = get(items).filter {
        it.mimeType.startsWith("text/") ||
        it.mimeType == "application/pdf" ||
        it.mimeType.contains("document") ||
        it.mimeType.contains("spreadsheet")
    }
}
