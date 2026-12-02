package com.azer.browser

import java.util.concurrent.atomic.AtomicBoolean

class AzerBrowserDownloadRuntimeCallbackBridge92(
    private val id: String,
    private val callback: AzerBrowserDownloadEngineBindingCallback89,
    private val registry: AzerBrowserDownloadRuntimeRegistry92
) : AzerBrowserDownloadEngineBindingCallback89 {

    private val terminal = AtomicBoolean(false)

    override fun onStarted(id: String) {
        if (!terminal.get()) {
            callback.onStarted(id)
        }
    }

    override fun onProgress(
        id: String,
        downloadedBytes: Long,
        totalBytes: Long
    ) {
        if (!terminal.get()) {
            callback.onProgress(
                id,
                downloadedBytes.coerceAtLeast(0L),
                totalBytes
            )
        }
    }

    override fun onCompleted(id: String) {
        if (terminal.compareAndSet(false, true)) {
            registry.remove(this.id)
            callback.onCompleted(id)
        }
    }

    override fun onFailed(id: String, message: String) {
        if (terminal.compareAndSet(false, true)) {
            registry.remove(this.id)
            callback.onFailed(id, message)
        }
    }

    override fun onCancelled(id: String) {
        if (terminal.compareAndSet(false, true)) {
            registry.remove(this.id)
            callback.onCancelled(id)
        }
    }
}
