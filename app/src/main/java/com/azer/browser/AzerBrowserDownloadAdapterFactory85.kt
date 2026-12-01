package com.azer.browser

class AzerBrowserDownloadAdapterFactory85 {

    fun create(
        config: AzerBrowserDownloadAdapterConfig85,
        engine: AzerBrowserDownloadAdapterEngine85
    ): AzerBrowserDownloadAdapterController85 {

        val registry =
            AzerBrowserDownloadAdapterRegistry85()

        val eventBus =
            AzerBrowserDownloadAdapterEventBus85()

        val validator =
            AzerBrowserDownloadAdapterValidator85(config)

        val completion =
            AzerBrowserDownloadAdapterCompletion85(
                registry,
                eventBus
            )

        val progressHandler =
            AzerBrowserDownloadAdapterProgressHandler85(
                registry,
                eventBus
            )

        val cancelHandler =
            AzerBrowserDownloadAdapterCancel85(
                engine,
                registry,
                eventBus
            )

        val starter =
            AzerBrowserDownloadAdapterStarter85(
                engine = engine,
                registry = registry,
                validator = validator,
                progressHandler = progressHandler,
                completion = completion,
                eventBus = eventBus
            )

        return AzerBrowserDownloadAdapterController85(
            starter = starter,
            cancelHandler = cancelHandler,
            registry = registry
        )
    }
}
