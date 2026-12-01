package com.azer.browser

class AzerBrowserDownloadQueueRuntimeFactory87 {

    fun create(
        config: AzerBrowserDownloadIntegrationConfig84,
        runtimeAdapter: AzerBrowserDownloadRuntimeAdapterFacade86
    ): AzerBrowserDownloadQueueRuntimeController87 {

        val store = AzerBrowserDownloadIntegrationStore84()
        val queue = AzerBrowserDownloadIntegrationQueue84()

        val validator = AzerBrowserDownloadIntegrationValidator84()

        val engine =
            AzerBrowserDownloadQueueRuntimeEngine87(runtimeAdapter)

        val registry =
            AzerBrowserDownloadQueueBridgeRegistry87()

        val eventBus =
            AzerBrowserDownloadIntegrationEventBus84()

        val completion =
            AzerBrowserDownloadIntegrationCompletion84(
                store,
                createCompletionRegistry(store, registry),
                eventBus
            )

        val scheduler =
            AzerBrowserDownloadIntegrationScheduler84(
                config = config,
                queue = queue,
                store = store,
                registry = createSchedulerRegistry(registry),
                engine = engine,
                completion = completion,
                eventBus = eventBus
            )

        val snapshotFactory =
            AzerBrowserDownloadIntegrationSnapshotFactory84(store)

        val facade =
            AzerBrowserDownloadIntegrationFacade84(
                controller = AzerBrowserDownloadIntegrationController84(
                    config = config,
                    store = store,
                    queue = queue,
                    validator = validator,
                    scheduler = scheduler,
                    snapshotFactory = snapshotFactory,
                    eventBus = eventBus
                ),
                eventBus = eventBus,
                store = store
            )

        val bridgeEventBus =
            AzerBrowserDownloadQueueBridgeEventBus87()

        val bridge =
            AzerBrowserDownloadQueueRuntimeEventBridge87(bridgeEventBus)

        val registration =
            AzerBrowserDownloadQueueRuntimeRegistration87(
                facade,
                bridge
            )

        return AzerBrowserDownloadQueueRuntimeController87(
            facade = facade,
            cancelHandler = AzerBrowserDownloadQueueRuntimeCancel87(
                engine,
                queue,
                store
            ),
            monitor = AzerBrowserDownloadQueueRuntimeMonitor87(store),
            registration = registration
        )
    }

    private fun createCompletionRegistry(
        store: AzerBrowserDownloadIntegrationStore84,
        registry: AzerBrowserDownloadQueueBridgeRegistry87
    ): AzerBrowserDownloadQueueBridgeRegistry87 {
        return registry
    }

    private fun createSchedulerRegistry(
        registry: AzerBrowserDownloadQueueBridgeRegistry87
    ): AzerBrowserDownloadQueueBridgeRegistry87 {
        return registry
    }
}
