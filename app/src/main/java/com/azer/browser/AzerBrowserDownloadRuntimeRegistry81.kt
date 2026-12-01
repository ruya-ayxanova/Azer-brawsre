package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadRuntimeRegistry81 {

    private val tasks =
        ConcurrentHashMap<String, AzerBrowserDownloadRuntimeTask81>()

    fun add(task: AzerBrowserDownloadRuntimeTask81): Boolean {
        return tasks.putIfAbsent(task.id, task) == null
    }

    fun get(id: String): AzerBrowserDownloadRuntimeTask81? {
        return tasks[id]
    }

    fun remove(id: String): AzerBrowserDownloadRuntimeTask81? {
        return tasks.remove(id)
    }

    fun all(): List<AzerBrowserDownloadRuntimeTask81> {
        return tasks.values.toList()
    }

    fun running(): List<AzerBrowserDownloadRuntimeTask81> {
        return tasks.values.filter {
            it.state == AzerBrowserDownloadRuntimeState81.RUNNING
        }
    }

    fun size(): Int = tasks.size
}
