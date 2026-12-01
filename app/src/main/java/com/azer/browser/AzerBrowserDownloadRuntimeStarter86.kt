package com.azer.browser

class AzerBrowserDownloadRuntimeStarter86(
    private val runtime: AzerBrowserDownloadRuntimeFacade81,
    private val requestFactory: AzerBrowserDownloadRuntimeRequestFactory86,
    private val callbacks: AzerBrowserDownloadRuntimeCallbackRegistry86,
    private val registration: AzerBrowserDownloadRuntimeEventRegistration86
) {

    @Synchronized
    fun start(
        request: AzerBrowserDownloadAdapterRequest85,
        callback: AzerBrowserDownloadAdapterCallback85
    ): AzerBrowserDownloadRuntimeStartResult86 {

        if (callbacks.contains(request.id)) {
            return AzerBrowserDownloadRuntimeStartResult86(
                request.id,
                false,
                "Bu indirme zaten başlatılmış"
            )
        }

        val mapping = try {
            requestFactory.create(request)
        } catch (e: Exception) {
            return AzerBrowserDownloadRuntimeStartResult86(
                request.id,
                false,
                e.message ?: "İstek hazırlanamadı"
            )
        }

        registration.register()

        if (!callbacks.register(request.id, callback)) {
            return AzerBrowserDownloadRuntimeStartResult86(
                request.id,
                false,
                "Callback kaydı yapılamadı"
            )
        }

        val started = try {
            runtime.execute(mapping.record, mapping.request)
        } catch (_: Exception) {
            false
        }

        if (!started) {
            callbacks.remove(request.id)
            return AzerBrowserDownloadRuntimeStartResult86(
                request.id,
                false,
                "Gerçek indirme motoru başlatılamadı"
            )
        }

        callback.onStarted(request.id)

        return AzerBrowserDownloadRuntimeStartResult86(
            request.id,
            true
        )
    }
}
