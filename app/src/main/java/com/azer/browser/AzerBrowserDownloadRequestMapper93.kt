package com.azer.browser

class AzerBrowserDownloadRequestMapper93 {

    fun map(
        request: AzerBrowserDownloadFlowRequest88
    ): AzerBrowserDownloadEngineBindingRequest89 {

        return AzerBrowserDownloadEngineBindingRequest89(
            id = request.id,
            url = request.url,
            destinationPath = request.destinationPath,
            headers = request.headers.toMap()
        )
    }
}
