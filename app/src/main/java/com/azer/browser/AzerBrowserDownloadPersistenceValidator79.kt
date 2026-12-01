package com.azer.browser

object AzerBrowserDownloadPersistenceValidator79 {

    fun isValid(
        record: AzerBrowserDownloadPersistentRecord79
    ): Boolean {

        if (record.id.isBlank()) return false
        if (record.url.isBlank()) return false
        if (record.fileName.isBlank()) return false
        if (record.downloadedBytes < 0L) return false

        if (record.totalBytes >= 0L &&
            record.downloadedBytes > record.totalBytes &&
            record.status !=
            AzerBrowserDownloadPersistentStatus79.INTERRUPTED
        ) {
            return false
        }

        return true
    }

    fun validRecords(
        records: List<AzerBrowserDownloadPersistentRecord79>
    ): List<AzerBrowserDownloadPersistentRecord79> {

        return records.filter(::isValid)
    }
}
