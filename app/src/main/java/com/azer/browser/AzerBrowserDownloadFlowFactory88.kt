package com.azer.browser

class AzerBrowserDownloadFlowFactory88 {

    fun create(
        config: AzerBrowserDownloadFlowConfig88,
        engine: AzerBrowserDownloadFlowEngine88
    ): AzerBrowserDownloadFlowController88 {

        val store = AzerBrowserDownloadFlowStore88()
        val queue = AzerBrowserDownloadFlowQueue88()
        val registry = AzerBrowserDownloadFlowRegistry88()
        val eventBus = AzerBrowserDownloadFlowEventBus88()

        val validator = AzerBrowserDownloadFlowValidator88()

        val scheduler = AzerBrowserDownloadFlowScheduler88(
            config = config,
            queue = queue,
            registry = registry
        )

        val completion = AzerBrowserDownloadFlowCompletion88(
            store = store,
            registry = registry,
            eventBus = eventBus
        )

        val cancelHandler = AzerBrowserDownloadFlowCancel88(
            engine = engine,
            queue = queue,
            registry = registry,
            completion = completion
        )

        return AzerBrowserDownloadFlowController88(
            config = config,
            engine = engine,
            store = store,
            queue = queue,
            registry = registry,
            validator = validator,
            scheduler = scheduler,
            completion = completion,
            cancelHandler = cancelHandler,
            eventBus = eventBus
        )
    }
}
