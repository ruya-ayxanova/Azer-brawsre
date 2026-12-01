package com.azer.browser

class AzerBrowserDownloadRuntimeMappingFactory86(
    private val mapper: AzerBrowserDownloadRuntimeMapper86
) {
    fun create(
        request: AzerBrowserDownloadAdapterRequest85
    ): AzerBrowserDownloadRuntimeMappingResult86 {
        return AzerBrowserDownloadRuntimeMappingResult86(
            record = mapper.createRecord(request),
            request = mapper.createRequest(request)
        )
    }
}
