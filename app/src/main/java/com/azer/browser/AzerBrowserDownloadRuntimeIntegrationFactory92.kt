package com.azer.browser

class AzerBrowserDownloadRuntimeIntegrationFactory92 {

    fun create(
        config: AzerBrowserDownloadBackendConfig90,
        runtime91: AzerBrowserDownloadBackendRuntimePort91
    ): AzerBrowserDownloadRuntimeIntegration92 {

        val registry = AzerBrowserDownloadRuntimeRegistry92()

        val runtimePort = AzerBrowserDownloadRuntimePortFactory92()
            .create(
                delegate = runtime91,
                registry = registry
            )

        val backend = AzerBrowserDownloadBackendFactory90()
            .create(
                config = config,
                runtime = runtimePort
            )

        val monitor = AzerBrowserDownloadRuntimeMonitor92(
            registry = registry,
            delegate = runtime91
        )

        val healthChecker = AzerBrowserDownloadRuntimeHealthChecker92(
            registry = registry,
            delegate = runtime91
        )

        return AzerBrowserDownloadRuntimeIntegration92(
            backend = backend,
            runtimePort = runtimePort,
            registry = registry,
            monitor = monitor,
            healthChecker = healthChecker
        )
    }
}
