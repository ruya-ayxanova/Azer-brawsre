package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadAdapterRegistry85 {

    private val tasks =
        ConcurrentHashMap<String, AzerBrowserDownloadAdapterTask85>()

    fun put(task: AzerBrowserDownloadAdapterTask85) {
        tasks[task.request.id] = task
    }

    fun get(id: String): AzerBrowserDownloadAdapterTask85? {
        return tasks[id]
    }

    fun remove(id: String): AzerBrowserDownloadAdapterTask85? {
        return tasks.remove(id)
    }

    fun contains(id: String): Boolean {
        return tasks.containsKey(id)
    }

    fun all(): List<AzerBrowserDownloadAdapterTask85> {
        return tasks.values.toList()
    }

    fun running(): List<AzerBrowserDownloadAdapterTask85> {
        return all().filter {
            it.state == AzerBrowserDownloadAdapterState85.RUNNING
        }
    }

    fun count(): Int {
        return tasks.size
    }

    fun clear() {
        tasks.clear()
    }
}
