package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadEngineTaskRegistry77 {

    private val tasks =
        ConcurrentHashMap<String, AzerBrowserDownloadEngineTask77>()

    fun add(task: AzerBrowserDownloadEngineTask77): Boolean {
        return tasks.putIfAbsent(task.request.id, task) == null
    }

    fun get(id: String): AzerBrowserDownloadEngineTask77? {
        return tasks[id]
    }

    fun remove(id: String): AzerBrowserDownloadEngineTask77? {
        return tasks.remove(id)
    }

    fun all(): List<AzerBrowserDownloadEngineTask77> {
        return tasks.values.toList()
    }

    fun contains(id: String): Boolean {
        return tasks.containsKey(id)
    }

    fun clear() {
        tasks.values.forEach { it.cancel() }
        tasks.clear()
    }
}
