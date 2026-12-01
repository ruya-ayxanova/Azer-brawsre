package com.azer.browser

class AzerBrowserDownloadQueueRunner82(
    private val scheduler: AzerBrowserDownloadQueueScheduler82,
    private val waiting: AzerBrowserDownloadQueueStore82,
    private val active: AzerBrowserDownloadQueueActiveRegistry82,
    private val starter: AzerBrowserDownloadQueueStarter82,
    private val notifier: AzerBrowserDownloadQueueNotifier82,
    private val completion: AzerBrowserDownloadQueueCompletionHandler82,
    private val runtime: AzerBrowserDownloadRuntimeFacade81,
    private val unifiedStore: AzerBrowserUnifiedDownloadStore80,
    private val eventBus: AzerBrowserUnifiedDownloadEventBus80
) {

    @Volatile
    private var stopped = false

    @Synchronized
    fun drain() {
        if (stopped) return

        while (scheduler.canStart()) {
            val item = scheduler.next() ?: break

            if (!active.add(item)) continue

            starter.removeStarted(item.id)

            notifier.notify(
                AzerBrowserDownloadQueueEvent82.Started(item.id)
            )

            val record = AzerBrowserUnifiedDownloadRecord80(
                id = item.id,
                url = item.request.url,
                fileName = item.request.fileName,
                destinationPath = item.request.destinationPath,
                mimeType = item.request.mimeType,
                status = AzerBrowserUnifiedDownloadStatus80.RUNNING
            )

            unifiedStore.put(record)

            val started = runtime.execute(record, item.request)

            if (!started) {
                active.remove(item.id)

                val failedRecord = record.copy(
                    status = AzerBrowserUnifiedDownloadStatus80.FAILED,
                    error = "İndirme motoru başlatılamadı",
                    updatedAt = System.currentTimeMillis()
                )

                unifiedStore.put(failedRecord)

                completion.failure(
                    item.id,
                    "İndirme motoru başlatılamadı"
                )

                continue
            }
        }

        notifier.notify(
            AzerBrowserDownloadQueueEvent82.SlotReleased(
                scheduler.activeCount()
            )
        )
    }

    @Synchronized
    fun onFinished(id: String, success: Boolean, error: String? = null) {
        active.remove(id)

        if (success) {
            completion.success(id)
        } else {
            completion.failure(id, error ?: "İndirme başarısız")
        }

        drain()
    }

    @Synchronized
    fun stopScheduling() {
        stopped = true
    }

    @Synchronized
    fun resumeScheduling() {
        stopped = false
        drain()
    }

    fun isStopped(): Boolean = stopped

    fun activeCount(): Int = active.size()

    fun waitingCount(): Int = waiting.size()
}
