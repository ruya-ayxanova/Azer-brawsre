package com.azer.browser

class AzerBrowserDownloadBootstrapFactory93 {

    fun create(
        backendConfig: AzerBrowserDownloadBackendConfig90,
        runtime: AzerBrowserDownloadRuntimeFacade81,
        eventBus: AzerBrowserUnifiedDownloadEventBus80,
        bootstrapConfig: AzerBrowserDownloadBootstrapConfig93 =
            AzerBrowserDownloadBootstrapConfig93()
    ): AzerBrowserDownloadBootstrap93 {

        val runtime91 =
            AzerBrowserDownloadRuntimePortFactory93().create(
                runtime = runtime,
                eventBus = eventBus
            )

        val integration =
            AzerBrowserDownloadRuntimeIntegrationFactory92().create(
                config = backendConfig,
                runtime91 = runtime91
            )

        val callbackRegistry =
            AzerBrowserDownloadCallbackRegistry93()

        val monitor =
            AzerBrowserDownloadBootstrapMonitor93(
                integration = integration,
                callbacks = callbackRegistry
            )

        return AzerBrowserDownloadBootstrap93(
            integration = integration,
            callbackRegistry = callbackRegistry,
            monitor = monitor,
            config = bootstrapConfig
        )
    }
}
