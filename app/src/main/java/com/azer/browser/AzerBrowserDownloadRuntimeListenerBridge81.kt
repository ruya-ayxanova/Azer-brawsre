package com.azer.browser

class AzerBrowserDownloadRuntimeListenerBridge81(
    private val initialRecord: AzerBrowserUnifiedDownloadRecord80,
    private val store: AzerBrowserUnifiedDownloadStore80,
    private val eventBus: AzerBrowserUnifiedDownloadEventBus80
) : AzerBrowserDownloadRuntimeListener81 {

    private fun update(
        status: AzerBrowserUnifiedDownloadStatus80,
        downloaded: Long = initialRecord.downloadedBytes,
        total: Long = initialRecord.totalBytes,
        error: String? = null
    ): AzerBrowserUnifiedDownloadRecord80 {

        val old = store.get(initialRecord.id) ?: initialRecord

        val updated =
            AzerBrowserUnifiedDownloadStateUpdater80.update(
                old = old,
                status = status,
                downloaded = downloaded,
                total = total,
                error = error
            )

        store.put(updated)

        eventBus.emit(
            AzerBrowserUnifiedDownloadEvent80.Updated(updated)
        )

        return updated
    }

    override fun onEvent(event: AzerBrowserDownloadRuntimeEvent81) {

        when (event) {

            is AzerBrowserDownloadRuntimeEvent81.Started -> {
                update(AzerBrowserUnifiedDownloadStatus80.RUNNING)
            }

            is AzerBrowserDownloadRuntimeEvent81.Progress -> {
                update(
                    status = AzerBrowserUnifiedDownloadStatus80.RUNNING,
                    downloaded = event.downloaded,
                    total = event.total
                )
            }

            is AzerBrowserDownloadRuntimeEvent81.Completed -> {
                val completed = update(
                    status = AzerBrowserUnifiedDownloadStatus80.COMPLETED,
                    downloaded = initialRecord.downloadedBytes,
                    error = null
                )

                eventBus.emit(
                    AzerBrowserUnifiedDownloadEvent80.Finished(completed)
                )
            }

            is AzerBrowserDownloadRuntimeEvent81.Failed -> {
                val failed = update(
                    status = AzerBrowserUnifiedDownloadStatus80.FAILED,
                    error = event.message
                )

                eventBus.emit(
                    AzerBrowserUnifiedDownloadEvent80.Error(
                        initialRecord.id,
                        event.message
                    )
                )
            }

            is AzerBrowserDownloadRuntimeEvent81.Cancelled -> {
                update(AzerBrowserUnifiedDownloadStatus80.CANCELLED)
            }
        }
    }
}
