package com.azer.browser

sealed class AzerBrowserDownloadControlEvent76 {

    data class TaskChanged(
        val task: AzerBrowserDownloadControlTask76
    ) : AzerBrowserDownloadControlEvent76()

    data class CommandCompleted(
        val result: AzerBrowserDownloadControlResult76
    ) : AzerBrowserDownloadControlEvent76()

    data class CommandFailed(
        val taskId: String,
        val reason: String
    ) : AzerBrowserDownloadControlEvent76()
}
