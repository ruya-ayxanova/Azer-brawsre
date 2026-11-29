package com.azer.browser

sealed class AzerBrowserPageLifecycleEvent64 {

    data class Started(
        val tabId: String,
        val url: String
    ) : AzerBrowserPageLifecycleEvent64()

    data class Progress(
        val tabId: String,
        val progress: Int
    ) : AzerBrowserPageLifecycleEvent64()

    data class Finished(
        val tabId: String,
        val url: String
    ) : AzerBrowserPageLifecycleEvent64()

    data class Failed(
        val tabId: String,
        val message: String
    ) : AzerBrowserPageLifecycleEvent64()

    data class Stopped(
        val tabId: String
    ) : AzerBrowserPageLifecycleEvent64()
}
