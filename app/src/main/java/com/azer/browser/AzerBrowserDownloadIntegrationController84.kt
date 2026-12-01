package com.azer.browser

class AzerBrowserDownloadIntegrationController84(
    private val config: AzerBrowserDownloadIntegrationConfig84,
    private val store: AzerBrowserDownloadIntegrationStore84,
    private val queue: AzerBrowserDownloadIntegrationQueue84,
    private val validator: AzerBrowserDownloadIntegrationValidator84,
    private val scheduler: AzerBrowserDownloadIntegrationScheduler84,
    private val snapshotFactory: AzerBrowserDownloadIntegrationSnapshotFactory84,
    private val eventBus: AzerBrowserDownloadIntegrationEventBus84
) {

    fun add(url: String, fileName: String): String? {
        val error = validator.validate(url, fileName)
        if (error != null) return null

        val item = AzerBrowserDownloadIntegrationItem84(
            id = AzerBrowserDownloadIntegrationId84.create(),
            url = url.trim(),
            fileName = fileName.trim()
        )

        store.put(item)
        queue.enqueue(item)

        eventBus.emit(
            AzerBrowserDownloadIntegrationEvent84.Added(item)
        )

        eventBus.emit(
            AzerBrowserDownloadIntegrationEvent84.QueueChanged(
                snapshotFactory.create()
            )
        )

        scheduler.schedule()
        return item.id
    }

    fun snapshot(): AzerBrowserDownloadIntegrationSnapshot84 {
        return snapshotFactory.create()
    }

    fun startQueue() {
        scheduler.schedule()
    }

    fun get(id: String): AzerBrowserDownloadIntegrationItem84? {
        return store.get(id)
    }
}
