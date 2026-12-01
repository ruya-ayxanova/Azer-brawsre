package com.azer.browser

import java.io.File

class AzerBrowserDownloadResumeFacade78(
    downloadDirectory: File
) {

    private val manager =
        AzerBrowserDownloadResumeManager78(
            downloadDirectory
        )

    fun download(
        url: String,
        fileName: String,
        listener: AzerBrowserDownloadResumeListener78
    ): String? {
        return manager.start(
            url,
            fileName,
            listener
        )
    }

    fun pause(id: String): Boolean {
        return manager.pause(id)
    }

    fun resume(id: String): Boolean {
        return manager.resume(id)
    }

    fun cancel(id: String): Boolean {
        return manager.cancel(id)
    }

    fun getTask(
        id: String
    ): AzerBrowserDownloadResumeState78? {
        return manager.getTask(id)
    }

    fun getTasks(): List<AzerBrowserDownloadResumeState78> {
        return manager.getTasks()
    }

    fun close() {
        manager.shutdown()
    }
}
