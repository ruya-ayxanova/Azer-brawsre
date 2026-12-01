package com.azer.browser

class AzerBrowserDownloadRuntimeListenerBridge81(
    private val id: String,
    private val eventBus: AzerBrowserUnifiedDownloadEventBus80
) : AzerBrowserDownloadRuntimeListener81 {

    override fun onEvent(event: AzerBrowserDownloadRuntimeEvent81) {

        when (event) {

            is AzerBrowserDownloadRuntimeEvent81.Started -> {
                eventBus.emit(
                    AzerBrowserUnifiedDownloadEvent80.Updated(
                        record(id, AzerBrowserUnifiedDownloadStatus80.RUNNING)
                    )
                )
            }

            is AzerBrowserDownloadRuntimeEvent81.Progress -> {
                eventBus.emit(
                    AzerBrowserUnifiedDownloadEvent80.Updated(
                        record(
                            id,
                            AzerBrowserUnifiedDownloadStatus80.RUNNING,
                            event.downloaded,
                            event.total
                        )
                    )
                )
            }

            is AzerBrowserDownloadRuntimeEvent81.Completed -> {
                eventBus.emit(
                    AzerBrowserUnifiedDownloadEvent80.Finished(
                        record(
                            id,
                            AzerBrowserUnifiedDownloadStatus80.COMPLETED,
                            error = null
                        )
                    )
                )
            }

            is AzerBrowserDownloadRuntimeEvent81.Failed -> {
                eventBus.emit(
                    AzerBrowserUnifiedDownloadEvent80.Error(
                        id,
                        event.message
                    )
                )
            }

            is AzerBrowserDownloadRuntimeEvent81.Cancelled -> {
                eventBus.emit(
                    AzerBrowserUnifiedDownloadEvent80.Updated(
                        record(id, AzerBrowserUnifiedDownloadStatus80.CANCELLED)
                    )
                )
            }
        }
    }

    private fun record(
        id: String,
        status: AzerBrowserUnifiedDownloadStatus80,
        downloaded: Long = 0,
        total: Long = -1,
        error: String? = null
    ): AzerBrowserUnifiedDownloadRecord80 {

        return AzerBrowserUnifiedDownloadRecord80(
            id = id,
            url = "",
            fileName = "",
            destinationPath = "",
            mimeType = "application/octet-stream",
            status = status,
            downloadedBytes = downloaded,
            totalBytes = total,
            error = error
        )
    }
}
