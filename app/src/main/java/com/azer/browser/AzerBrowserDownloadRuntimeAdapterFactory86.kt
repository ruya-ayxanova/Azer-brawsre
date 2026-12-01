package com.azer.browser

class AzerBrowserDownloadRuntimeAdapterFactory86 {

    fun create(
        runtime: AzerBrowserDownloadRuntimeFacade81,
        eventBus: AzerBrowserUnifiedDownloadEventBus80,
        mapper: AzerBrowserDownloadRuntimeMapper86
    ): Triple<
        AzerBrowserDownloadRuntimeEngineAdapter86,
        AzerBrowserDownloadRuntimeCallbackRegistry86,
        AzerBrowserDownloadRuntimeEventRegistration86
    > {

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

        val engine =
            AzerBrowserDownloadRuntimeEngineAdapter86(
                starter = starter,
                runtime = runtime
            )

        return Triple(engine, callbacks, registration)
    }
}
