package com.azer.browser

class AzerBrowserDownloadRuntimeAdapterCallback86(
    private val onStart: (String) -> Unit = {},
    private val onProgressChanged:
        (AzerBrowserDownloadAdapterProgress85) -> Unit = {},
    private val onSuccess:
        (AzerBrowserDownloadAdapterResult85) -> Unit = {},
    private val onError:
        (AzerBrowserDownloadAdapterResult85) -> Unit = {},
    private val onCancel: (String) -> Unit = {}
) : AzerBrowserDownloadAdapterCallback85 {

    override fun onStarted(id: String) {
        onStart(id)
    }

    override fun onProgress(
        progress: AzerBrowserDownloadAdapterProgress85
    ) {
        onProgressChanged(progress)
    }

    override fun onCompleted(
        result: AzerBrowserDownloadAdapterResult85
    ) {
        onSuccess(result)
    }

    override fun onFailed(
        result: AzerBrowserDownloadAdapterResult85
    ) {
        onError(result)
    }

    override fun onCancelled(id: String) {
        onCancel(id)
    }
}
