package com.azer.browser

data class AzerBrowserDownloadBackendConfig90(
    val maxActiveTasks: Int = 2,
    val allowHttp: Boolean = true,
    val allowHttps: Boolean = true
) {
    init {
        require(maxActiveTasks > 0)
    }
}
