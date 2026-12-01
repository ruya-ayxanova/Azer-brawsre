package com.azer.browser

class AzerBrowserDownloadRuntimeEventBridge86(
    private val callbacks: AzerBrowserDownloadRuntimeCallbackRegistry86,
    private val mapper: AzerBrowserDownloadRuntimeEventMapper86
) : AzerBrowserUnifiedDownloadListener80 {

    override fun onEvent(event: AzerBrowserUnifiedDownloadEvent80) {
        when (event) {
            is AzerBrowserUnifiedDownloadEvent80.Finished -> {
                val record = event.record
                val callback = callbacks.remove(record.id) ?: return

                callback.onCompleted(
                    AzerBrowserDownloadAdapterResult85(
                        id = record.id,
                        success = true,
                        filePath = record.destinationPath,
                        downloadedBytes = record.downloadedBytes,
                        totalBytes = record.totalBytes
                    )
                )
            }

            is AzerBrowserUnifiedDownloadEvent80.Error -> {
                val callback = callbacks.remove(event.id) ?: return

                callback.onFailed(
                    AzerBrowserDownloadAdapterResult85(
                        id = event.id,
                        success = false,
                        error = event.message
                    )
                )
            }

            is AzerBrowserUnifiedDownloadEvent80.Updated -> {
                val record = event.record
                val callback = callbacks.get(record.id) ?: return
                val status = record.status.toString()

                when {
                    mapper.isCancelled(status) -> {
                        callbacks.remove(record.id)
                        callback.onCancelled(record.id)
                    }

                    mapper.isFailed(status) -> {
                        callbacks.remove(record.id)
                        callback.onFailed(
                            AzerBrowserDownloadAdapterResult85(
                                id = record.id,
                                success = false,
                                error = record.error ?: "İndirme başarısız"
                            )
                        )
                    }

                    else -> {
                        callback.onProgress(
                            AzerBrowserDownloadAdapterProgress85(
                                id = record.id,
                                downloadedBytes = record.downloadedBytes,
                                totalBytes = record.totalBytes,
                                percent = mapper.progressPercent(
                                    record.downloadedBytes,
                                    record.totalBytes
                                )
                            )
                        )
                    }
                }
            }

            is AzerBrowserUnifiedDownloadEvent80.Added -> Unit
            is AzerBrowserUnifiedDownloadEvent80.Removed -> {
                callbacks.remove(event.id)
            }
        }
    }
}
