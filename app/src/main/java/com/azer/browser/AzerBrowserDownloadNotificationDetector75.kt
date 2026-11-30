package com.azer.browser

object AzerBrowserDownloadNotificationDetector75 {

    fun findChanges(
        previous: List<AzerBrowserDownloadRecord73>,
        current: List<AzerBrowserDownloadRecord73>
    ): List<AzerBrowserDownloadRecord73> {

        val oldRecords = previous.associateBy { it.id }

        return current.filter { record ->
            val oldStatus = oldRecords[record.id]?.status

            when (record.status) {
                AzerBrowserDownloadRecordStatus73.COMPLETED ->
                    oldStatus !=
                        AzerBrowserDownloadRecordStatus73.COMPLETED

                AzerBrowserDownloadRecordStatus73.FAILED ->
                    oldStatus !=
                        AzerBrowserDownloadRecordStatus73.FAILED

                else -> false
            }
        }
    }
}
