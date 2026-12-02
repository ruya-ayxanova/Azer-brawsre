package com.azer.browser

class AzerBrowserDownloadRuntimePort92(
    private val delegate: AzerBrowserDownloadBackendRuntimePort91,
    private val registry: AzerBrowserDownloadRuntimeRegistry92
) : AzerBrowserDownloadBackendRuntimePort90 {

    override fun start(
        request: AzerBrowserDownloadEngineBindingRequest89,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): Boolean {
        if (!AzerBrowserDownloadRuntimeValidator92.isValid(request)) {
            return false
        }

        if (!registry.register(request.id)) {
            return false
        }

        val bridge = AzerBrowserDownloadRuntimeCallbackBridge92(
            id = request.id,
            callback = callback,
            registry = registry
        )

        val accepted = try {
            delegate.start(request, bridge)
        } catch (_: Exception) {
            false
        }

        if (!accepted) {
            registry.remove(request.id)
        }

        return accepted
    }

    override fun cancel(id: String): Boolean {
        if (!registry.contains(id)) return false
        return delegate.cancel(id)
    }

    override fun isRunning(id: String): Boolean {
        return registry.contains(id) && delegate.isRunning(id)
    }
}
