package com.azer.browser

object AzerBrowserDownloadUiStatus96 {

    fun label(status: String): String {
        return when (status) {
            "QUEUED" -> "Waiting"
            "RUNNING" -> "Downloading"
            "PAUSED" -> "Paused"
            "COMPLETED" -> "Completed"
            "FAILED" -> "Failed"
            "CANCELLED" -> "Cancelled"
            "INTERRUPTED" -> "Interrupted"
            else -> "Unknown"
        }
    }
}
