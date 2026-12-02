package com.azer.browser

class AzerBrowserDownloadRuntimeBuilder92 {

    fun build(
        config: AzerBrowserDownloadBackendConfig90,
        runtime91: AzerBrowserDownloadBackendRuntimePort91
    ): AzerBrowserDownloadRuntimeIntegration92 {

        return AzerBrowserDownloadRuntimeIntegrationFactory92()
            .create(
                config = config,
                runtime91 = runtime91
            )
    }
}
