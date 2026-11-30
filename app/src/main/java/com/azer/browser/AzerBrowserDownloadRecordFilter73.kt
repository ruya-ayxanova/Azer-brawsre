package com.azer.browser

object AzerBrowserDownloadRecordFilter73 {

    fun apply(
        records: List<AzerBrowserDownloadRecord73>,
        filter: AzerBrowserDownloadRecordStatus73?
    ): List<AzerBrowserDownloadRecord73> {

        if (filter == null) return records

        return records.filter {
            it.status == filter
        }
    }
}
