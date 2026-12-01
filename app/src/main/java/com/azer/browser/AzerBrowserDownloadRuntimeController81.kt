package com.azer.browser

class AzerBrowserDownloadRuntimeController81(
    private val store: AzerBrowserUnifiedDownloadStore80,
    private val queue: AzerBrowserUnifiedDownloadQueue80,
    private val registry: AzerBrowserDownloadRuntimeRegistry81,
    private val engine: AzerBrowserDownloadRuntimeEngine81,
    private val eventBus: AzerBrowserUnifiedDownloadEventBus80
) {

    fun start(
        record: AzerBrowserUnifiedDownloadRecord80,
        request: AzerBrowserUnifiedDownloadRequest80
    ): Boolean {

        val error =
            AzerBrowserDownloadRuntimeValidator81.validate(request)

        if (error != null) return false

        val task =
            AzerBrowserDownloadRuntimeTaskAdapter81.create(
                record,
                request
            )

        if (!registry.add(task)) return false

        queue.remove(record.id)

        val bridge =
    AzerBrowserDownloadRuntimeListenerBridge81(
        initialRecord = record,
        store = store,
        eventBus = eventBus
    )

        engine.start(task, bridge) { result ->

            val old = store.get(record.id) ?: record

            val status = when {
                result.success ->
                    AzerBrowserUnifiedDownloadStatus80.COMPLETED

                task.state == AzerBrowserDownloadRuntimeState81.CANCELLED ->
                    AzerBrowserUnifiedDownloadStatus80.CANCELLED

                else ->
                    AzerBrowserUnifiedDownloadStatus80.FAILED
            }

            val updated =
                AzerBrowserUnifiedDownloadStateUpdater80.update(
                    old = old,
                    status = status,
                    downloaded = result.downloadedBytes,
                    total = task.totalBytes,
                    error = result.error
                )

            store.put(updated)

            eventBus.emit(
                AzerBrowserUnifiedDownloadEvent80.Updated(updated)
            )

            registry.remove(record.id)
        }

        return true
    }

    fun cancel(id: String): Boolean {
        val task = registry.get(id) ?: return false
        return AzerBrowserDownloadRuntimeCancel81.cancel(task)
    }

    fun getTask(id: String): AzerBrowserDownloadRuntimeTask81? {
        return registry.get(id)
    }

    fun runningTasks(): List<AzerBrowserDownloadRuntimeTask81> {
        return registry.running()
    }
}
