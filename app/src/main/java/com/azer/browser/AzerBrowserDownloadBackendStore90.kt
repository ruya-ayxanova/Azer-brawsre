package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadBackendStore90 {

    private val tasks =
        ConcurrentHashMap<String, AzerBrowserDownloadBackendTask90>()

    fun put(task: AzerBrowserDownloadBackendTask90) {
        tasks[task.id] = task
    }

    fun get(id: String): AzerBrowserDownloadBackendTask90? {
        return tasks[id]
    }

    fun update(
        id: String,
        transform: (AzerBrowserDownloadBackendTask90) ->
            AzerBrowserDownloadBackendTask90
    ): AzerBrowserDownloadBackendTask90? {
        return tasks.computeIfPresent(id) { _, old ->
            transform(old)
        }
    }

    fun remove(id: String): AzerBrowserDownloadBackendTask90? {
        return tasks.remove(id)
    }

    fun all(): List<AzerBrowserDownloadBackendTask90> {
        return tasks.values.toList()
    }

    fun clear() {
        tasks.clear()
    }
}
