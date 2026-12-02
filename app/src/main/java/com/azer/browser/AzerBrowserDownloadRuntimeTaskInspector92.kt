package com.azer.browser

class AzerBrowserDownloadRuntimeTaskInspector92(
    private val monitor: AzerBrowserDownloadRuntimeMonitor92
) {

    fun inspect(id: String): AzerBrowserDownloadRuntimeSnapshot92 {
        return monitor.snapshot(id)
    }

    fun runningTasks(): List<String> {
        return monitor.activeIds().filter {
            monitor.isRunning(it)
        }
    }

    fun runningCount(): Int {
        return runningTasks().size
    }
}
