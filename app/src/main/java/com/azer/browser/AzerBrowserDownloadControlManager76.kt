package com.azer.browser

class AzerBrowserDownloadControlManager76(
    private val controller: AzerBrowserDownloadControlController76
) {

    fun pause(taskId: String): AzerBrowserDownloadControlResult76 {
        return controller.execute(
            taskId,
            AzerBrowserDownloadControlType76.PAUSE
        )
    }

    fun resume(taskId: String): AzerBrowserDownloadControlResult76 {
        return controller.execute(
            taskId,
            AzerBrowserDownloadControlType76.RESUME
        )
    }

    fun cancel(taskId: String): AzerBrowserDownloadControlResult76 {
        return controller.execute(
            taskId,
            AzerBrowserDownloadControlType76.CANCEL
        )
    }

    fun getTasks(): List<AzerBrowserDownloadControlTask76> {
        return controller.getAllTasks()
    }

    fun getCapabilities(
        taskId: String
    ): AzerBrowserDownloadControlCapabilities76? {
        return controller.capabilities(taskId)
    }
}
