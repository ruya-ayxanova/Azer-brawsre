package com.azer.browser

class AzerBrowserDownloadFlowController88(
    private val config: AzerBrowserDownloadFlowConfig88,
    private val engine: AzerBrowserDownloadFlowEngine88,
    private val store: AzerBrowserDownloadFlowStore88,
    private val queue: AzerBrowserDownloadFlowQueue88,
    private val registry: AzerBrowserDownloadFlowRegistry88,
    private val validator: AzerBrowserDownloadFlowValidator88,
    private val scheduler: AzerBrowserDownloadFlowScheduler88,
    private val completion: AzerBrowserDownloadFlowCompletion88,
    private val cancelHandler: AzerBrowserDownloadFlowCancel88,
    private val eventBus: AzerBrowserDownloadFlowEventBus88
) {

    private val lock = Any()

    fun add(request: AzerBrowserDownloadFlowRequest88): Boolean {
        if (!validator.validate(request)) return false

        synchronized(lock) {
            if (store.get(request.id) != null) return false

            store.put(
                AzerBrowserDownloadFlowItem88(
                    request = request,
                    status = AzerBrowserDownloadFlowStatus88.QUEUED
                )
            )

            queue.enqueue(request.id)
        }

        eventBus.emit(
            AzerBrowserDownloadFlowEvent88.Added(request.id)
        )

        schedule()
        return true
    }

    fun cancel(id: String): Boolean {
        val cancelled = cancelHandler.cancel(id)
        if (cancelled) schedule()
        return cancelled
    }

    fun schedule() {
        while (true) {
            val id = scheduler.reserveNext() ?: return
            val item = store.get(id)

            if (item == null) {
                scheduler.release(id)
                continue
            }

            store.update(id) {
                it.copy(status = AzerBrowserDownloadFlowStatus88.STARTING)
            }

            val callback = createCallback()

            val started = try {
                engine.start(item.request, callback)
            } catch (error: Exception) {
                false
            }

            if (!started) {
                completion.finish(
                    id,
                    AzerBrowserDownloadFlowResult88.Failed(
                        "İndirme motoru görevi başlatamadı."
                    )
                )
                continue
            }

            store.update(id) { current ->
                if (current.status == AzerBrowserDownloadFlowStatus88.STARTING) {
                    current.copy(status = AzerBrowserDownloadFlowStatus88.RUNNING)
                } else {
                    current
                }
            }

            if (store.get(id)?.status ==
                AzerBrowserDownloadFlowStatus88.RUNNING
            ) {
                eventBus.emit(
                    AzerBrowserDownloadFlowEvent88.Started(id)
                )
            }
        }
    }

    private fun createCallback(): AzerBrowserDownloadFlowCallback88 {
        return object : AzerBrowserDownloadFlowCallback88 {

            override fun onStarted(id: String) {
                store.update(id) { current ->
                    if (current.status == AzerBrowserDownloadFlowStatus88.STARTING) {
                        current.copy(status = AzerBrowserDownloadFlowStatus88.RUNNING)
                    } else {
                        current
                    }
                }
            }

            override fun onProgress(
                id: String,
                downloadedBytes: Long,
                totalBytes: Long
            ) {
                val current = store.get(id) ?: return
                if (current.status != AzerBrowserDownloadFlowStatus88.RUNNING) {
                    return
                }

                store.update(id) {
                    it.copy(
                        downloadedBytes = downloadedBytes.coerceAtLeast(0L),
                        totalBytes = totalBytes
                    )
                }

                eventBus.emit(
                    AzerBrowserDownloadFlowEvent88.Progress(
                        id,
                        downloadedBytes,
                        totalBytes
                    )
                )
            }

            override fun onCompleted(id: String) {
                if (completion.finish(
                        id,
                        AzerBrowserDownloadFlowResult88.Completed
                    )
                ) {
                    schedule()
                }
            }

            override fun onFailed(id: String, message: String) {
                if (completion.finish(
                        id,
                        AzerBrowserDownloadFlowResult88.Failed(message)
                    )
                ) {
                    schedule()
                }
            }

            override fun onCancelled(id: String) {
                if (completion.finish(
                        id,
                        AzerBrowserDownloadFlowResult88.Cancelled
                    )
                ) {
                    schedule()
                }
            }
        }
    }

    fun snapshot(): AzerBrowserDownloadFlowSnapshot88 {
        val items = store.all()

        return AzerBrowserDownloadFlowSnapshot88(
            items = items,
            waitingCount = queue.size(),
            activeCount = registry.count(),
            completedCount = items.count {
                it.status == AzerBrowserDownloadFlowStatus88.COMPLETED
            },
            failedCount = items.count {
                it.status == AzerBrowserDownloadFlowStatus88.FAILED
            },
            cancelledCount = items.count {
                it.status == AzerBrowserDownloadFlowStatus88.CANCELLED
            }
        )
    }

    fun get(id: String): AzerBrowserDownloadFlowItem88? {
        return store.get(id)
    }
}
