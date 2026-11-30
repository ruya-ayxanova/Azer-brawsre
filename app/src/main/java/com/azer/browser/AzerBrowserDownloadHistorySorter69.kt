package com.azer.browser

class AzerBrowserDownloadHistorySorter69 {

    fun newest(items: List<AzerBrowserDownloadHistoryItem69>) =
        items.sortedByDescending { it.createdAt }

    fun oldest(items: List<AzerBrowserDownloadHistoryItem69>) =
        items.sortedBy { it.createdAt }

    fun largest(items: List<AzerBrowserDownloadHistoryItem69>) =
        items.sortedByDescending { it.totalBytes }

    fun smallest(items: List<AzerBrowserDownloadHistoryItem69>) =
        items.sortedBy { it.totalBytes }

    fun alphabetical(items: List<AzerBrowserDownloadHistoryItem69>) =
        items.sortedBy { it.fileName.lowercase() }
}
