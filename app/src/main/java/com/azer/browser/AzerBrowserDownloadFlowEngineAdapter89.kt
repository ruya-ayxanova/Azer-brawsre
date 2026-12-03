package com.azer.browser

import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicBoolean

class AzerBrowserDownloadFlowEngineAdapter89(
    private val backend: AzerBrowserDownloadEngineBackend89,
    private val mapper: AzerBrowserDownloadEngineBindingMapper89,
    private val validator: AzerBrowserDownloadEngineBindingValidator89
) : AzerBrowserDownloadFlowEngine88 {

    private val active: MutableSet<String> =
        ConcurrentHashMap.newKeySet<String>()

    private val callbacks =
        ConcurrentHashMap<String, AzerBrowserDownloadEngineBindingCallback89>()

    override fun start(
        request: AzerBrowserDownloadFlowRequest88,
        callback: AzerBrowserDownloadFlowCallback88
    ): Boolean {

        if (!validator.validate(request)) return false

        val id = request.id
        val terminal = AtomicBoolean(false)

        val backendCallback =
            object : AzerBrowserDownloadEngineBindingCallback89 {

                override fun onStarted(id: String) {
                    if (!terminal.get()) callback.onStarted(id)
                }

                override fun onProgress(
                    id: String,
                    downloadedBytes: Long,
                    totalBytes: Long
                ) {
                    if (!terminal.get()) {
                        callback.onProgress(
                            id,
                            downloadedBytes,
                            totalBytes
                        )
                    }
                }

                override fun onCompleted(id: String) {
                    if (terminal.compareAndSet(false, true)) {
                        active.remove(id)
                        callbacks.remove(id)
                        callback.onCompleted(id)
                    }
                }

                override fun onFailed(id: String, message: String) {
                    if (terminal.compareAndSet(false, true)) {
                        active.remove(id)
                        callbacks.remove(id)
                        callback.onFailed(id, message)
                    }
                }

                override fun onCancelled(id: String) {
                    if (terminal.compareAndSet(false, true)) {
                        active.remove(id)
                        callbacks.remove(id)
                        callback.onCancelled(id)
                    }
                }
            }

        if (callbacks.putIfAbsent(id, backendCallback) != null) {
            return false
        }

        active.add(id)

        val accepted = try {
            backend.start(mapper.map(request), backendCallback)
        } catch (_: Exception) {
            false
        }

        if (!accepted) {
            terminal.set(true)
            active.remove(id)
            callbacks.remove(id)
            return false
        }

        return true
    }

    override fun cancel(id: String): Boolean {
        return try {
            backend.cancel(id)
        } catch (_: Exception) {
            false
        }
    }

    // "override" kaldırıldı: arayüzde isRunning tanımlı değil
    fun isRunning(id: String): Boolean {
        return active.contains(id)
    }

    fun callbackCount(): Int {
        return callbacks.size
    }
}
