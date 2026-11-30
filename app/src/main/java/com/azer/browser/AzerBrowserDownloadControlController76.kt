package com.azer.browser

class AzerBrowserDownloadControlController76(
    private val store: AzerBrowserDownloadControlStore76,
    private val handler: AzerBrowserDownloadControlHandler76,
    private val eventBus: AzerBrowserDownloadControlEventBus76
) {

    fun register(task: AzerBrowserDownloadControlTask76) {
        store.put(task)

        eventBus.publish(
            AzerBrowserDownloadControlEvent76.TaskChanged(task)
        )
    }

    fun getTask(taskId: String): AzerBrowserDownloadControlTask76? {
        return store.get(taskId)
    }

    fun getAllTasks(): List<AzerBrowserDownloadControlTask76> {
        return store.all()
    }

    fun capabilities(
        taskId: String
    ): AzerBrowserDownloadControlCapabilities76? {

        val task = store.get(taskId) ?: return null

        return AzerBrowserDownloadControlCapabilities76.from(task)
    }

    fun execute(
        taskId: String,
        type: AzerBrowserDownloadControlType76
    ): AzerBrowserDownloadControlResult76 {

        val result = handler.execute(
            AzerBrowserDownloadControlCommand76(
                taskId = taskId,
                type = type
            )
        )

        eventBus.publish(
            AzerBrowserDownloadControlEvent76.CommandCompleted(result)
        )

        store.get(taskId)?.let { task ->
            eventBus.publish(
                AzerBrowserDownloadControlEvent76.TaskChanged(task)
            )
        }

        return result
    }

    fun remove(taskId: String) {
        store.remove(taskId)
    }
}
