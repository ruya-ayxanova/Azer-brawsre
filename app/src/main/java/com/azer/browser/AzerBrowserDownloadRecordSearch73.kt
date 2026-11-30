package com.azer.browser

object AzerBrowserDownloadRecordSearch73 {

    fun search(
        records: List<AzerBrowserDownloadRecord73>,
        query: String
    ): List<AzerBrowserDownloadRecord73> {

        val value = query.trim()

        if (value.isEmpty()) return records

        return records.filter { record ->
            record.fileName.contains(value, ignoreCase = true) ||
                record.sourceUrl.contains(value, ignoreCase = true)
        }
    }
}
