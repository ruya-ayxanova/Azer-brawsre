
package com.azer.browser

class AzerBrowserDownloadBackendIntegrationFactory91 {

    fun create(
        config: AzerBrowserDownloadBackendConfig90,
        runtime: AzerBrowserDownloadRuntimeFacade81,
        eventBus: AzerBrowserUnifiedDownloadEventBus80
    ): AzerBrowserDownloadBackendFacade90 {

        val runtimePort =
            AzerBrowserDownloadBackendRuntimePortFactory91()
                .create(runtime, eventBus)

        return AzerBrowserDownloadBackendFactory90()
            .create(config, runtimePort)
    }
}
