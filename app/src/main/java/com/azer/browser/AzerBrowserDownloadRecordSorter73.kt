package com.azer.browser

enum class AzerBrowserDownloadSort73 {
    NEWEST,
    OLDEST,
    NAME,
    LARGEST,
    PROGRESS
}

object AzerBrowserDownloadRecordSorter73 {

    fun sort(
        records: List<AzerBrowserDownloadRecord73>,
        mode: AzerBrowserDownloadSort73
    ): List<AzerBrowserDownloadRecord73> {

        return when (mode) {
            AzerBrowserDownloadSort73.NEWEST ->
                records.sortedByDescending { it.updatedAt }

            AzerBrowserDownloadSort73.OLDEST ->
                records.sortedBy { it.updatedAt }

            AzerBrowserDownloadSort73.NAME ->
                records.sortedBy { it.fileName.lowercase() }

            AzerBrowserDownloadSort73.LARGEST ->
                records.sortedByDescending { it.totalBytes }

            AzerBrowserDownloadSort73.PROGRESS ->
                records.sortedByDescending { it.progress }
        }
    }
}
