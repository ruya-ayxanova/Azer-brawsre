package com.azer.browser

class AzerBrowserDownloadRuntimeAdapterBuilder86 {

    fun build(
        runtime: AzerBrowserDownloadRuntimeFacade81,
        eventBus: AzerBrowserUnifiedDownloadEventBus80,
        mapper: AzerBrowserDownloadRuntimeMapper86
    ): AzerBrowserDownloadRuntimeAdapterFacade86 {

        val components =
            AzerBrowserDownloadRuntimeAdapterFactory86().create(
                runtime = runtime,
                eventBus = eventBus,
                mapper = mapper
            )

        val engine = components.first
        val callbacks = components.second
        val registration = components.third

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
