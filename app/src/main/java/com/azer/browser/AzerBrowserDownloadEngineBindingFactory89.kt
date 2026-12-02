package com.azer.browser

class AzerBrowserDownloadEngineBindingFactory89 {

    fun create(
        config: AzerBrowserDownloadEngineBindingConfig89,
        backend: AzerBrowserDownloadEngineBackend89
    ): AzerBrowserDownloadFlowEngineAdapter89 {

        val validator =
            AzerBrowserDownloadEngineBindingValidator89(config)

        val mapper =
            AzerBrowserDownloadEngineBindingMapper89()

        return AzerBrowserDownloadFlowEngineAdapter89(
            backend = backend,
            mapper = mapper,
            validator = validator
        )
    }
}
