package com.azer.browser

class AzerBrowserDownloadBackendFactory90 {

    fun create(
        config: AzerBrowserDownloadBackendConfig90,
        runtime: AzerBrowserDownloadBackendRuntimePort90
    ): AzerBrowserDownloadBackendFacade90 {

        val store = AzerBrowserDownloadBackendStore90()
        val registry = AzerBrowserDownloadBackendRegistry90()
        val callbacks = AzerBrowserDownloadBackendCallbackRegistry90()
        val eventBus = AzerBrowserDownloadBackendEventBus90()

        val validator =
            AzerBrowserDownloadBackendValidator90(config)

        val runtimeAdapter =
            AzerBrowserDownloadBackendRuntimeAdapter90(runtime)

        val engine =
            AzerBrowserDownloadBackendEngine90(runtimeAdapter)

        val completion =
            AzerBrowserDownloadBackendCompletion90(
                store = store,
                registry = registry,
                callbacks = callbacks,
                eventBus = eventBus
            )

        val controller =
            AzerBrowserDownloadBackendController90(
                config = config,
                engine = engine,
                store = store,
                registry = registry,
                validator = validator,
                callbacks = callbacks,
                completion = completion,
                eventBus = eventBus
            )

        val monitor =
            AzerBrowserDownloadBackendMonitor90(
                controller = controller,
                engine = engine
            )

        return AzerBrowserDownloadBackendFacade90(
            controller = controller,
            monitor = monitor,
            eventBus = eventBus
        )
    }
}
