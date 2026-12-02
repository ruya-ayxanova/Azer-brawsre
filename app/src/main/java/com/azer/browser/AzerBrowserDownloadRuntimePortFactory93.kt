package com.azer.browser

class AzerBrowserDownloadRuntimePortFactory93 {

    fun create(
        runtime: AzerBrowserDownloadRuntimeFacade81,
        eventBus: AzerBrowserUnifiedDownloadEventBus80
    ): AzerBrowserDownloadBackendRuntimePort91 {

        return AzerBrowserDownloadBackendRuntimePortFactory91()
            .create(
                runtime = runtime,
                eventBus = eventBus
            )
    }
}
