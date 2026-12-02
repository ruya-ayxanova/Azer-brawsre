
package com.azer.browser

class AzerBrowserDownloadBackendRuntimePortFactory91 {

    fun create(
        runtime: AzerBrowserDownloadRuntimeFacade81,
        eventBus: AzerBrowserUnifiedDownloadEventBus80
    ): AzerBrowserDownloadBackendRuntimePort91 {

        return AzerBrowserDownloadBackendRuntimePort91(
            runtime = runtime,
            eventBus = eventBus
        )
    }
}
