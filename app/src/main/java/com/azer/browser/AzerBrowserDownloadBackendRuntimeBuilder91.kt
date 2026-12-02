
package com.azer.browser

class AzerBrowserDownloadBackendRuntimeBuilder91 {

    fun create(
        runtime: AzerBrowserDownloadRuntimeFacade81,
        eventBus80: AzerBrowserUnifiedDownloadEventBus80,
        config: AzerBrowserDownloadBackendConfig90
    ): AzerBrowserDownloadBackendRuntimeIntegration91 {

        val runtimePort =
            AzerBrowserDownloadBackendRuntimePortFactory91()
                .create(runtime, eventBus80)

        val monitor =
            AzerBrowserDownloadBackendRuntimeMonitor91(runtime)

        val registry =
            AzerBrowserDownloadBackendRuntimeRegistry91()

        val eventBus =
            AzerBrowserDownloadBackendRuntimeEventBus91()

        val observer =
            AzerBrowserDownloadBackendRuntimeObserver91(
                monitor,
                registry,
                eventBus
            )

        val healthMonitor =
            AzerBrowserDownloadBackendRuntimeHealthMonitor91(
                monitor,
                config
            )

        val coordinator =
            AzerBrowserDownloadBackendRuntimeCoordinator91(
                monitor,
                observer,
                healthMonitor
            )

        return AzerBrowserDownloadBackendRuntimeIntegration91(
            runtimePort = runtimePort,
            monitor = monitor,
            registry = registry,
            eventBus = eventBus,
            coordinator = coordinator
        )
    }
}
