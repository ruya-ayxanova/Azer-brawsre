package com.azer.browser

interface AzerBrowserDownloadControlEngine76 {

    fun pause(taskId: String): Boolean

    fun resume(taskId: String): Boolean

    fun cancel(taskId: String): Boolean

    fun isRunning(taskId: String): Boolean
}
