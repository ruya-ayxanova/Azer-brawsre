package com.azer.browser

data class AzerBrowserDownloadRange76(
    val startByte: Long,
    val endByte: Long? = null
) {

    init {
        require(startByte >= 0L)
        require(endByte == null || endByte >= startByte)
    }

    fun headerValue(): String {
        return if (endByte == null) {
            "bytes=$startByte-"
        } else {
            "bytes=$startByte-$endByte"
        }
    }

    companion object {
        fun fromDownloadedBytes(
            downloadedBytes: Long
        ): AzerBrowserDownloadRange76 {
            return AzerBrowserDownloadRange76(
                startByte = downloadedBytes.coerceAtLeast(0L)
            )
        }
    }
}
