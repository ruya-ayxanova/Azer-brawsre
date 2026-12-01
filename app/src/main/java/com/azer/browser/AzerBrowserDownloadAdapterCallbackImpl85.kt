package com.azer.browser

class AzerBrowserDownloadAdapterCallbackImpl85(
    private val id: String,
    private val progressHandler: AzerBrowserDownloadAdapterProgressHandler85,
    private val completion: AzerBrowserDownloadAdapterCompletion85,
    private val eventBus: AzerBrowserDownloadAdapterEventBus85
) : AzerBrowserDownloadAdapterCallback85 {

    override fun onStarted(id: String) {
        eventBus.emit(
            AzerBrowserDownloadAdapterEvent85.Started(id)
        )
    }

    override fun onProgress(
        progress: AzerBrowserDownloadAdapterProgress85
    ) {
        progressHandler.update(
            progress.id,
            progress.downloadedBytes,
            progress.totalBytes
        )
    }

    override fun onCompleted(
        result: AzerBrowserDownloadAdapterResult85
    ) {
        completion.complete(result)
    }

    override fun onFailed(
        result: AzerBrowserDownloadAdapterResult85
    ) {
        completion.complete(
            result.copy(success = false)
        )
    }

    override fun onCancelled(id: String) {
        eventBus.emit(
            AzerBrowserDownloadAdapterEvent85.Cancelled(id)
        )
    }
}
