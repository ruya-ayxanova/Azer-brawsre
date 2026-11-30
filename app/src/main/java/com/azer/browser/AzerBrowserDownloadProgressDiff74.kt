package com.azer.browser

object AzerBrowserDownloadProgressDiff74 {

    fun compare(
        previous: List<AzerBrowserDownloadRecord73>,
        current: List<AzerBrowserDownloadRecord73>
    ): List<AzerBrowserDownloadProgressChange74> {

        val oldById = previous.associateBy { it.id }

        return current.mapNotNull { item ->
            val old = oldById[item.id]

            val progressChanged =
                old?.progress != item.progress

            val statusChanged =
                old?.status != item.status

            if (old == null || progressChanged || statusChanged) {
                AzerBrowserDownloadProgressChange74(
                    id = item.id,
                    oldProgress = old?.progress,
                    newProgress = item.progress,
                    oldStatus = old?.status,
                    newStatus = item.status,
                    statusChanged = statusChanged,
                    progressChanged = progressChanged
                )
            } else {
                null
            }
        }
    }
}
