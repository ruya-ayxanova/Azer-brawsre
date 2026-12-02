
package com.azer.browser

data class AzerBrowserDownloadBackendRuntimeProgress91(
    val id: String,
    val downloadedBytes: Long,
    val totalBytes: Long
) {

    val percentage: Int
        get() {
            if (totalBytes <= 0) return 0

            return (
                downloadedBytes.toDouble() /
                    totalBytes.toDouble() * 100.0
                ).toInt().coerceIn(0, 100)
        }
}
