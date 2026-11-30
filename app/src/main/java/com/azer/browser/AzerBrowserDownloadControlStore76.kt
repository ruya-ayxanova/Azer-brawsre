package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadControlStore76 {

    private val tasks = ConcurrentHashMap<
            String,
            AzerBrowserDownloadControlTask76
            >()

    fun put(task: AzerBrowserDownloadControlTask76) {
        tasks[task.id] = task
    }

    fun get(taskId: String): AzerBrowserDownloadControlTask76? {
        return tasks[taskId]
    }

    fun remove(taskId: String): AzerBrowserDownloadControlTask76? {
        return tasks.remove(taskId)
    }

    fun all(): List<AzerBrowserDownloadControlTask76> {
        return tasks.values.toList()
    }

    fun update(
        taskId: String,
        transform: (
            AzerBrowserDownloadControlTask76
        ) -> AzerBrowserDownloadControlTask76
    ): AzerBrowserDownloadControlTask76? {

        var updated: AzerBrowserDownloadControlTask76? = null

        tasks.computeIfPresent(taskId) { _, old ->
            transform(old).also {
                updated = it
            }
        }

        return updated
    }

    fun clear() {
        tasks.clear()
    }
}
