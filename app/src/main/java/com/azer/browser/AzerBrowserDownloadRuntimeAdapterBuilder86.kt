package com.azer.browser

class AzerBrowserDownloadRuntimeAdapterBuilder86 {

    fun build(
        runtime: AzerBrowserDownloadRuntimeFacade81,
        eventBus: AzerBrowserUnifiedDownloadEventBus80,
        mapper: AzerBrowserDownloadRuntimeMapper86
    ): AzerBrowserDownloadRuntimeAdapterFacade86 {

        val engine =
            AzerBrowserDownloadRuntimeAdapterFactory86().create(
                runtime = runtime,
                eventBus = eventBus,
                mapper = mapper
            )

        val callbacks =
            AzerBrowserDownloadRuntimeCallbackRegistry86()

        val eventMapper =
            AzerBrowserDownloadRuntimeEventMapper86()

        val bridge =
            AzerBrowserDownloadRuntimeEventBridge86(
                callbacks,
                eventMapper
            )

        val registration =
            AzerBrowserDownloadRuntimeEventRegistration86(
                eventBus,
                bridge
            )

        val monitor =
            AzerBrowserDownloadRuntimeAdapterMonitor86(
                runtime,
                callbacks,
                registration
            )

        val cleanup =
            AzerBrowserDownloadRuntimeCallbackCleanup86(
                callbacks,
                registration
            )

        val controller =
            AzerBrowserDownloadRuntimeAdapterController86(
                adapter = engine,
                monitor = monitor,
                cleanup = cleanup
            )

        return AzerBrowserDownloadRuntimeAdapterFacade86(controller)
    }
}
