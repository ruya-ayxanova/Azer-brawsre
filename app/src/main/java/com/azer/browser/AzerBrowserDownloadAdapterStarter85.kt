package com.azer.browser

class AzerBrowserDownloadAdapterStarter85(
    private val engine: AzerBrowserDownloadAdapterEngine85,
    private val registry: AzerBrowserDownloadAdapterRegistry85,
    private val validator: AzerBrowserDownloadAdapterValidator85,
    private val progressHandler: AzerBrowserDownloadAdapterProgressHandler85,
    private val completion: AzerBrowserDownloadAdapterCompletion85,
    private val eventBus: AzerBrowserDownloadAdapterEventBus85
) {

    fun start(
        request: AzerBrowserDownloadAdapterRequest85
    ): Boolean {

        val error = validator.validate(request)
        if (error != null) return false

        val task = AzerBrowserDownloadAdapterTask85(
            request = request,
            state = AzerBrowserDownloadAdapterState85.PREPARING
        )

        registry.put(task)

        task.state = AzerBrowserDownloadAdapterState85.RUNNING

        val callback =
            AzerBrowserDownloadAdapterCallbackImpl85(
                id = request.id,
                progressHandler = progressHandler,
                completion = completion,
                eventBus = eventBus
            )

        val started = try {
            engine.start(request, callback)
        } catch (_: Exception) {
            false
        }

        if (!started) {
            task.state = AzerBrowserDownloadAdapterState85.FAILED
            task.error = "İndirme motoru başlatılamadı"

            completion.complete(
                AzerBrowserDownloadAdapterResult85(
                    id = request.id,
                    success = false,
                    error = task.error
                )
            )
        }

        return started
    }
}
