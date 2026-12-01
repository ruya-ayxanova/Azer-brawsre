package com.azer.browser

class AzerBrowserDownloadRuntimeAdapterFactory86 {

    fun create(
        runtime: AzerBrowserDownloadRuntimeFacade81,
        eventBus: AzerBrowserUnifiedDownloadEventBus80,
        mapper: AzerBrowserDownloadRuntimeMapper86
    ): AzerBrowserDownloadRuntimeEngineAdapter86 {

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

        val mappingFactory =
            AzerBrowserDownloadRuntimeMappingFactory86(mapper)

        val requestFactory =
            AzerBrowserDownloadRuntimeRequestFactory86(mappingFactory)

        val starter =
            AzerBrowserDownloadRuntimeStarter86(
                runtime = runtime,
                requestFactory = requestFactory,
                callbacks = callbacks,
                registration = registration
            )

        return AzerBrowserDownloadRuntimeEngineAdapter86(
            starter = starter,
            runtime = runtime
        )
    }
}
