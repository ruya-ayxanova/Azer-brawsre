package com.azer.browser

sealed class AzerBrowserPageEvent63 {

    data class Started(
        val tabId: String,
        val url: String
    ) : AzerBrowserPageEvent63()

    data class Progress(
        val tabId: String,
        val value: Int
    ) : AzerBrowserPageEvent63()

    data class Finished(
        val tabId: String,
        val url: String
    ) : AzerBrowserPageEvent63()

    data class TitleChanged(
        val tabId: String,
        val title: String
    ) : AzerBrowserPageEvent63()

    data class Error(
        val tabId: String,
        val message: String
    ) : AzerBrowserPageEvent63()

    data class UrlChanged(
        val tabId: String,
        val url: String
    ) : AzerBrowserPageEvent63()
}
