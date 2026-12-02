package com.azer.browser

import java.util.concurrent.atomic.AtomicBoolean

class AzerBrowserDownloadBackendController90(
    private val config: AzerBrowserDownloadBackendConfig90,
    private val engine: AzerBrowserDownloadEngineBackend89,
    private val store: AzerBrowserDownloadBackendStore90,
    private val registry: AzerBrowserDownloadBackendRegistry90,
    private val validator: AzerBrowserDownloadBackendValidator90,
    private val callbacks: AzerBrowserDownloadBackendCallbackRegistry90,
    private val completion: AzerBrowserDownloadBackendCompletion90,
    private val eventBus: AzerBrowserDownloadBackendEventBus90
) {

    private val lock = Any()

    fun start(
        request: AzerBrowserDownloadEngineBindingRequest89,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): AzerBrowserDownloadBackendResult90 {

        if (!validator.validate(request)) {
            return AzerBrowserDownloadBackendResult90.Rejected(
                request.id,
                "İndirme isteği geçersiz."
            )
        }

        synchronized(lock) {
            if (store.get(request.id) != null) {
                return AzerBrowserDownloadBackendResult90.Rejected(
                    request.id,
                    "Görev kimliği zaten kayıtlı."
                )
            }

            if (registry.count() >= config.maxActiveTasks) {
                return AzerBrowserDownloadBackendResult90.Rejected(
                    request.id,
                    "Eşzamanlı indirme sınırına ulaşıldı."
                )
            }

            if (!registry.register(request.id)) {
                return AzerBrowserDownloadBackendResult90.Rejected(
                    request.id,
                    "Görev zaten çalışıyor."
                )
            }

            store.put(
                AzerBrowserDownloadBackendTask90(
                    id = request.id,
                    request = request,
                    state = AzerBrowserDownloadEngineBindingState89.STARTING
                )
            )
        }

        val terminal = AtomicBoolean(false)

        val bridge = object : AzerBrowserDownloadEngineBindingCallback89 {

            override fun onStarted(id: String) {
                store.update(id) {
                    if (it.state == AzerBrowserDownloadEngineBindingState89.STARTING) {
                        it.copy(state = AzerBrowserDownloadEngineBindingState89.RUNNING)
                    } else {
                        it
                    }
                }

                callback.onStarted(id)
                eventBus.emit(AzerBrowserDownloadBackendEvent90.Started(id))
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

                    eventBus.emit(
                        AzerBrowserDownloadBackendEvent90.Progress(
                            id,
                            downloadedBytes,
                            totalBytes
                        )
                    )
                }
            }

            override fun onCompleted(id: String) {
                if (terminal.compareAndSet(false, true)) {
                    completion.complete(
                        id,
                        AzerBrowserDownloadEngineBindingState89.COMPLETED
                    )
                    callback.onCompleted(id)
                }
            }

            override fun onFailed(id: String, message: String) {
                if (terminal.compareAndSet(false, true)) {
                    completion.complete(
                        id,
                        AzerBrowserDownloadEngineBindingState89.FAILED,
                        message
                    )
                    callback.onFailed(id, message)
                }
            }

            override fun onCancelled(id: String) {
                if (terminal.compareAndSet(false, true)) {
                    completion.complete(
                        id,
                        AzerBrowserDownloadEngineBindingState89.CANCELLED
                    )
                    callback.onCancelled(id)
                }
            }
        }

        callbacks.register(request.id, bridge)

        val accepted = try {
            engine.start(request, bridge)
        } catch (_: Exception) {
            false
        }

        if (!accepted) {
            if (terminal.compareAndSet(false, true)) {
                completion.complete(
                    request.id,
                    AzerBrowserDownloadEngineBindingState89.FAILED,
                    "Motor görevi başlatamadı."
                )
            }

            return AzerBrowserDownloadBackendResult90.Rejected(
                request.id,
                "Motor görevi başlatamadı."
            )
        }

        store.update(request.id) {
            if (it.state == AzerBrowserDownloadEngineBindingState89.STARTING) {
                it.copy(state = AzerBrowserDownloadEngineBindingState89.RUNNING)
            } else {
                it
            }
        }

        return AzerBrowserDownloadBackendResult90.Accepted(request.id)
    }

    fun cancel(id: String): Boolean {
        if (!registry.contains(id)) return false

        val accepted = try {
            engine.cancel(id)
        } catch (_: Exception) {
            false
        }

        if (!accepted) return false

        val callback = callbacks.get(id)

        callback?.onCancelled(id)

        return true
    }

    fun get(id: String): AzerBrowserDownloadBackendTask90? {
        return store.get(id)
    }

    fun all(): List<AzerBrowserDownloadBackendTask90> {
        return store.all()
    }

    fun activeCount(): Int {
        return registry.count()
    }
}
