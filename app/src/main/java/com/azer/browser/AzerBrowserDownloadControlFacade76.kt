package com.azer.browser

class AzerBrowserDownloadControlFacade76(
    private val manager: AzerBrowserDownloadControlManager76
) {

    fun pause(
        taskId: String
    ): AzerBrowserDownloadControlResult76 {
        return manager.pause(taskId)
    }

    fun resume(
        taskId: String
    ): AzerBrowserDownloadControlResult76 {
        return manager.resume(taskId)
    }

    fun cancel(
        taskId: String
    ): AzerBrowserDownloadControlResult76 {
        return manager.cancel(taskId)
    }

    fun tasks(): List<AzerBrowserDownloadControlTask76> {
        return manager.getTasks()
    }

    fun capabilities(
        taskId: String
    ): AzerBrowserDownloadControlCapabilities76? {
        return manager.getCapabilities(taskId)
    }
}
