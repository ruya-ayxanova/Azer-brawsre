package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadBackendCompletion90(
    private val store: AzerBrowserDownloadBackendStore90,
    private val registry: AzerBrowserDownloadBackendRegistry90,
    private val callbacks: AzerBrowserDownloadBackendCallbackRegistry90,
    private val eventBus: AzerBrowserDownloadBackendEventBus90
) {

    private val terminalIds =
        ConcurrentHashMap.newKeySet<String>()

    fun complete(
        id: String,
        state: AzerBrowserDownloadEngineBindingState89,
        error: String? = null
    ): Boolean {

        if (state != AzerBrowserDownloadEngineBindingState89.COMPLETED &&
            state != AzerBrowserDownloadEngineBindingState89.FAILED &&
            state != AzerBrowserDownloadEngineBindingState89.CANCELLED
        ) {
            return false
        }

        if (!terminalIds.add(id)) return false

        val task = store.update(id) {
            it.copy(state = state, error = error)
        }

        registry.unregister(id)
        callbacks.remove(id)

        if (task == null) {
            terminalIds.remove(id)
            return false
        }

        val event = when (state) {
            AzerBrowserDownloadEngineBindingState89.COMPLETED ->
                AzerBrowserDownloadBackendEvent90.Completed(id)

            AzerBrowserDownloadEngineBindingState89.FAILED ->
                AzerBrowserDownloadBackendEvent90.Failed(
                    id,
                    error ?: "İndirme başarısız oldu."
                )

            AzerBrowserDownloadEngineBindingState89.CANCELLED ->
                AzerBrowserDownloadBackendEvent90.Cancelled(id)

            else -> return false
        }

        eventBus.emit(event)
        return true
    }

    fun isTerminal(id: String): Boolean {
        return terminalIds.contains(id)
    }
}
