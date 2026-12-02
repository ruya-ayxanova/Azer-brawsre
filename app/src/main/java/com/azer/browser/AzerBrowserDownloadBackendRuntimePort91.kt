
package com.azer.browser

import java.io.File
import java.net.URLConnection
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicLong

class AzerBrowserDownloadBackendRuntimePort91(
    private val runtime: AzerBrowserDownloadRuntimeFacade81,
    private val eventBus: AzerBrowserUnifiedDownloadEventBus80
) : AzerBrowserDownloadBackendRuntimePort90 {

    private val listeners =
        ConcurrentHashMap<String, AzerBrowserUnifiedDownloadListener80>()

    override fun start(
        request: AzerBrowserDownloadEngineBindingRequest89,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): Boolean {

        if (listeners.containsKey(request.id)) {
            return false
        }

        val fileName =
            File(request.destinationPath).name.ifBlank {
                "download_${request.id}"
            }

        val mimeType =
            URLConnection.guessContentTypeFromName(fileName)
                ?: "application/octet-stream"

        val record =
            AzerBrowserUnifiedDownloadRecord80(
                id = request.id,
                url = request.url,
                fileName = fileName,
                destinationPath = request.destinationPath,
                mimeType = mimeType,
                status = AzerBrowserUnifiedDownloadStatus80.QUEUED
            )

        val runtimeRequest =
            AzerBrowserUnifiedDownloadRequest80(
                url = request.url,
                fileName = fileName,
                destinationPath = request.destinationPath,
                mimeType = mimeType,
                headers = request.headers.toMap()
            )

        val terminal = AtomicBoolean(false)
        val started = AtomicBoolean(false)
        val lastProgress = AtomicLong(-1L)

        lateinit var listener: AzerBrowserUnifiedDownloadListener80

        fun cleanup() {
            listeners.remove(request.id, listener)
            eventBus.unsubscribe(listener)
        }

        listener = object : AzerBrowserUnifiedDownloadListener80 {

            override fun onEvent(event: AzerBrowserUnifiedDownloadEvent80) {

                when (event) {

                    is AzerBrowserUnifiedDownloadEvent80.Updated -> {

                        val updated = event.record

                        if (updated.id != request.id) return

                        when (updated.status) {

                            AzerBrowserUnifiedDownloadStatus80.RUNNING -> {

                                if (started.compareAndSet(false, true)) {
                                    callback.onStarted(request.id)
                                }

                                val previous =
                                    lastProgress.getAndSet(
                                        updated.downloadedBytes
                                    )

                                if (updated.downloadedBytes > previous) {
                                    callback.onProgress(
                                        request.id,
                                        updated.downloadedBytes,
                                        updated.totalBytes
                                    )
                                }
                            }

                            AzerBrowserUnifiedDownloadStatus80.CANCELLED -> {

                                if (terminal.compareAndSet(false, true)) {
                                    cleanup()
                                    callback.onCancelled(request.id)
                                }
                            }

                            else -> Unit
                        }
                    }

                    is AzerBrowserUnifiedDownloadEvent80.Finished -> {

                        if (event.record.id != request.id) return

                        if (terminal.compareAndSet(false, true)) {
                            cleanup()
                            callback.onCompleted(request.id)
                        }
                    }

                    is AzerBrowserUnifiedDownloadEvent80.Error -> {

                        if (event.id != request.id) return

                        if (terminal.compareAndSet(false, true)) {
                            cleanup()
                            callback.onFailed(
                                request.id,
                                event.message
                            )
                        }
                    }

                    else -> Unit
                }
            }
        }

        if (listeners.putIfAbsent(request.id, listener) != null) {
            return false
        }

        eventBus.subscribe(listener)

        val accepted = try {
            runtime.execute(record, runtimeRequest)
        } catch (_: Exception) {
            false
        }

        if (!accepted) {
            cleanup()
            return false
        }

        return true
    }

    override fun cancel(id: String): Boolean {
        if (!listeners.containsKey(id)) return false

        return try {
            runtime.cancel(id)
        } catch (_: Exception) {
            false
        }
    }

    override fun isRunning(id: String): Boolean {

        val task = try {
            runtime.getTask(id)
        } catch (_: Exception) {
            null
        } ?: return false

        return task.state != AzerBrowserDownloadRuntimeState81.COMPLETED &&
            task.state != AzerBrowserDownloadRuntimeState81.FAILED &&
            task.state != AzerBrowserDownloadRuntimeState81.CANCELLED
    }
}
package com.azer.browser

import java.io.File
import java.net.URLConnection
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicLong

class AzerBrowserDownloadBackendRuntimePort91(
    private val runtime: AzerBrowserDownloadRuntimeFacade81,
    private val eventBus: AzerBrowserUnifiedDownloadEventBus80
) : AzerBrowserDownloadBackendRuntimePort90 {

    private val listeners =
        ConcurrentHashMap<String, AzerBrowserUnifiedDownloadListener80>()

    override fun start(
        request: AzerBrowserDownloadEngineBindingRequest89,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): Boolean {

        if (listeners.containsKey(request.id)) {
            return false
        }

        val fileName =
            File(request.destinationPath).name.ifBlank {
                "download_${request.id}"
            }

        val mimeType =
            URLConnection.guessContentTypeFromName(fileName)
                ?: "application/octet-stream"

        val record =
            AzerBrowserUnifiedDownloadRecord80(
                id = request.id,
                url = request.url,
                fileName = fileName,
                destinationPath = request.destinationPath,
                mimeType = mimeType,
                status = AzerBrowserUnifiedDownloadStatus80.QUEUED
            )

        val runtimeRequest =
            AzerBrowserUnifiedDownloadRequest80(
                url = request.url,
                fileName = fileName,
                destinationPath = request.destinationPath,
                mimeType = mimeType,
                headers = request.headers.toMap()
            )

        val terminal = AtomicBoolean(false)
        val started = AtomicBoolean(false)
        val lastProgress = AtomicLong(-1L)

        lateinit var listener: AzerBrowserUnifiedDownloadListener80

        fun cleanup() {
            listeners.remove(request.id, listener)
            eventBus.unsubscribe(listener)
        }

        listener = object : AzerBrowserUnifiedDownloadListener80 {

            override fun onEvent(event: AzerBrowserUnifiedDownloadEvent80) {

                when (event) {

                    is AzerBrowserUnifiedDownloadEvent80.Updated -> {

                        val updated = event.record

                        if (updated.id != request.id) return

                        when (updated.status) {

                            AzerBrowserUnifiedDownloadStatus80.RUNNING -> {

                                if (started.compareAndSet(false, true)) {
                                    callback.onStarted(request.id)
                                }

                                val previous =
                                    lastProgress.getAndSet(
                                        updated.downloadedBytes
                                    )

                                if (updated.downloadedBytes > previous) {
                                    callback.onProgress(
                                        request.id,
                                        updated.downloadedBytes,
                                        updated.totalBytes
                                    )
                                }
                            }

                            AzerBrowserUnifiedDownloadStatus80.CANCELLED -> {

                                if (terminal.compareAndSet(false, true)) {
                                    cleanup()
                                    callback.onCancelled(request.id)
                                }
                            }

                            else -> Unit
                        }
                    }

                    is AzerBrowserUnifiedDownloadEvent80.Finished -> {

                        if (event.record.id != request.id) return

                        if (terminal.compareAndSet(false, true)) {
                            cleanup()
                            callback.onCompleted(request.id)
                        }
                    }

                    is AzerBrowserUnifiedDownloadEvent80.Error -> {

                        if (event.id != request.id) return

                        if (terminal.compareAndSet(false, true)) {
                            cleanup()
                            callback.onFailed(
                                request.id,
                                event.message
                            )
                        }
                    }

                    else -> Unit
                }
            }
        }

        if (listeners.putIfAbsent(request.id, listener) != null) {
            return false
        }

        eventBus.subscribe(listener)

        val accepted = try {
            runtime.execute(record, runtimeRequest)
        } catch (_: Exception) {
            false
        }

        if (!accepted) {
            cleanup()
            return false
        }

        return true
    }

    override fun cancel(id: String): Boolean {
        if (!listeners.containsKey(id)) return false

        return try {
            runtime.cancel(id)
        } catch (_: Exception) {
            false
        }
    }

    override fun isRunning(id: String): Boolean {

        val task = try {
            runtime.getTask(id)
        } catch (_: Exception) {
            null
        } ?: return false

        return task.state != AzerBrowserDownloadRuntimeState81.COMPLETED &&
            task.state != AzerBrowserDownloadRuntimeState81.FAILED &&
            task.state != AzerBrowserDownloadRuntimeState81.CANCELLED
    }
}
