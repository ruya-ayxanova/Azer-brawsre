package com.azer.browser

class AzerBrowserDownloadMonitorQuery74(
    private val repository: AzerBrowserDownloadRecordRepository73
) {
    fun execute(): Result<List<AzerBrowserDownloadRecord73>> {
        return runCatching {
            repository.loadAll()
        }
    }
}
