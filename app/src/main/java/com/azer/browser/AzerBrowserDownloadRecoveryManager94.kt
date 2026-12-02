package com.azer.browser

class AzerBrowserDownloadRecoveryManager94(
    private val repository: AzerBrowserDownloadPersistenceRepository94
) {

    fun recover(): AzerBrowserDownloadRecoveryResult94 {
        var restored = 0
        var interrupted = 0
        var invalid = 0

        repository.getAll().forEach { record ->
            when (record.status) {
                AzerBrowserUnifiedDownloadStatus80.RUNNING,
                AzerBrowserUnifiedDownloadStatus80.QUEUED -> {
                    val updated = record.copy(
                        status = AzerBrowserUnifiedDownloadStatus80.INTERRUPTED,
                        updatedAt = System.currentTimeMillis(),
                        error = "Download interrupted by application shutdown"
                    )
                    repository.save(updated)
                    interrupted++
                }

                else -> {
                    restored++
                }
            }
        }

        return AzerBrowserDownloadRecoveryResult94(
            restored = restored,
            interrupted = interrupted,
            invalid = invalid
        )
    }
}
