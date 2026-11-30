package com.azer.browser

enum class AzerBrowserDownloadLiveFilter72 {
    ALL,
    ACTIVE,
    COMPLETED,
    FAILED,
    PAUSED;

    companion object {
        fun from(value: String): AzerBrowserDownloadLiveFilter72 {
            return runCatching {
                value.trim().uppercase()
                    .let { valueOf(it) }
            }.getOrDefault(ALL)
        }
    }
}
