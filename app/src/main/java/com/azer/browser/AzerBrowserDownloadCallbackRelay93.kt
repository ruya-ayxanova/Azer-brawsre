package com.azer.browser

import java.util.concurrent.atomic.AtomicBoolean

class AzerBrowserDownloadCallbackRelay93(
    private val id: String,
    private val target: AzerBrowserDownloadEngineBindingCallback89,
    private val registry: AzerBrowserDownloadCallbackRegistry93
) : AzerBrowserDownloadEngineBindingCallback89 {

    private val terminal = AtomicBoolean(false)

    override fun onStarted(id: String) {
        if (!terminal.get()) {
            target.onStarted(id)
        }
    }

    override fun onProgress(
        id: String,
        downloadedBytes: Long,
        totalBytes: Long
    ) {
        if (!terminal.get()) {
            target.onProgress(
                id,
                downloadedBytes.coerceAtLeast(0L),
                totalBytes
            )
        }
    }

    override fun onCompleted(id: String) {
        finish {
            target.onCompleted(id)
        }
    }

    override fun onFailed(id: String, message: String) {
        finish {
            target.onFailed(id, message)
        }
    }

    override fun onCancelled(id: String) {
        finish {
            target.onCancelled(id)
        }
    }

    private fun finish(action: () -> Unit) {
        if (terminal.compareAndSet(false, true)) {
            registry.remove(id)
            action()
        }
    }
}
