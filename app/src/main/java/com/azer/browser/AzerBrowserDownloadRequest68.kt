
package com.azer.browser

data class AzerBrowserDownloadRequest68(
    val url: String,
    val fileName: String,
    val mimeType: String? = null,
    val description: String = "Azer Browser download",
    val allowMetered: Boolean = true,
    val allowRoaming: Boolean = false
)
