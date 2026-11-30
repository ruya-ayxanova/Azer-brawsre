
package com.azer.browser

class AzerBrowserDownloadEngineQuery68(
    private val engine: AzerBrowserDownloadEngine68
) {

    fun get(id: Long): AzerBrowserDownloadEngineInfo68? {
        if (id < 0) return null
        return engine.query(id)
    }

    fun isCompleted(id: Long): Boolean {
        val info = get(id) ?: return false
        return info.status == 8
    }

    fun isRunning(id: Long): Boolean {
        val info = get(id) ?: return false
        return info.status == 2
    }

    fun isFailed(id: Long): Boolean {
        val info = get(id) ?: return false
        return info.status == 16
    }
}
