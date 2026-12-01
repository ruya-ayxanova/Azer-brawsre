package com.azer.browser

object AzerBrowserDownloadPersistenceMapper79 {

    fun fromResumeState(
        state: AzerBrowserDownloadResumeState78,
        filePath: String
    ): AzerBrowserDownloadPersistentRecord79 {

        val status = when (state.status) {
            AzerBrowserDownloadResumeStatus78.QUEUED ->
                AzerBrowserDownloadPersistentStatus79.QUEUED

            AzerBrowserDownloadResumeStatus78.DOWNLOADING ->
                AzerBrowserDownloadPersistentStatus79.DOWNLOADING

            AzerBrowserDownloadResumeStatus78.PAUSED ->
                AzerBrowserDownloadPersistentStatus79.PAUSED

            AzerBrowserDownloadResumeStatus78.COMPLETED ->
                AzerBrowserDownloadPersistentStatus79.COMPLETED

            AzerBrowserDownloadResumeStatus78.FAILED ->
                AzerBrowserDownloadPersistentStatus79.FAILED

            AzerBrowserDownloadResumeStatus78.CANCELLED ->
                AzerBrowserDownloadPersistentStatus79.CANCELLED
        }

        val now = System.currentTimeMillis()

        return AzerBrowserDownloadPersistentRecord79(
            id = state.id,
            url = state.url,
            fileName = state.fileName,
            filePath = filePath,
            status = status,
            downloadedBytes = state.downloadedBytes,
            totalBytes = state.totalBytes,
            etag = state.etag,
            lastModified = state.lastModified,
            createdAt = now,
            updatedAt = now
        )
    }

    fun interrupted(
        record: AzerBrowserDownloadPersistentRecord79
    ): AzerBrowserDownloadPersistentRecord79 {

        val newStatus = when (record.status) {
            AzerBrowserDownloadPersistentStatus79.DOWNLOADING ->
                AzerBrowserDownloadPersistentStatus79.INTERRUPTED

            else -> record.status
        }

        return record.copy(
            status = newStatus,
            updatedAt = System.currentTimeMillis()
        )
    }
}
