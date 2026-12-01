package com.azer.browser

class AzerBrowserDownloadIntegrationScheduler84(
    private val config: AzerBrowserDownloadIntegrationConfig84,
    private val queue: AzerBrowserDownloadIntegrationQueue84,
    private val store: AzerBrowserDownloadIntegrationStore84,
    private val registry: AzerBrowserDownloadIntegrationRegistry84,
    private val engine: AzerBrowserDownloadIntegrationEngine84,
    private val completion: AzerBrowserDownloadIntegrationCompletion84,
    private val eventBus: AzerBrowserDownloadIntegrationEventBus84
) {

    @Synchronized
    fun schedule() {
        if (!config.autoContinue) return

        while (registry.count() < config.maxConcurrentDownloads) {
            val item = queue.next() ?: return

            if (item.status != AzerBrowserDownloadIntegrationStatus84.WAITING) {
                continue
            }

            item.status = AzerBrowserDownloadIntegrationStatus84.RUNNING

            if (!registry.register(item.id)) {
                item.status = AzerBrowserDownloadIntegrationStatus84.WAITING
                queue.enqueue(item)
                return
            }

            eventBus.emit(
                AzerBrowserDownloadIntegrationEvent84.Started(item.id)
            )

            val started = try {
                engine.start(item) { result ->
                    completion.complete(result)
                    schedule()
                }
            } catch (e: Exception) {
                completion.complete(
                    AzerBrowserDownloadIntegrationResult84(
                        id = item.id,
                        success = false,
                        message = e.message ?: "Motor başlatılamadı"
                    )
                )
                false
            }

            if (!started) {
                completion.complete(
                    AzerBrowserDownloadIntegrationResult84(
                        id = item.id,
                        success = false,
                        message = "İndirme başlatılamadı"
                    )
                )
            }
        }
    }
}
