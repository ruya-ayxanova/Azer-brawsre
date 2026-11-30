package com.azer.browser

data class AzerBrowserDownloadRecordResult73(
    val records: List<AzerBrowserDownloadRecord73>,
    val statistics: AzerBrowserDownloadRecordStatistics73,
    val query: AzerBrowserDownloadRecordQuery73,
    val loadedAt: Long = System.currentTimeMillis(),
    val error: String? = null
) {
    val isSuccessful: Boolean
        get() = error == null
}
