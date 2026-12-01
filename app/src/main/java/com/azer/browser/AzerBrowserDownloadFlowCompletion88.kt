package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadFlowCompletion88(
    private val store: AzerBrowserDownloadFlowStore88,
    private val registry: AzerBrowserDownloadFlowRegistry88,
    private val eventBus: AzerBrowserDownloadFlowEventBus88
) {

    private val completedIds =
        ConcurrentHashMap.newKeySet<String>()

    fun finish(
        id: String,
        result: AzerBrowserDownloadFlowResult88
    ): Boolean {

        if (!completedIds.add(id)) return false

        val item = store.update(id) { old ->
            when (result) {
                is AzerBrowserDownloadFlowResult88.Completed ->
                    old.copy(
                        status = AzerBrowserDownloadFlowStatus88.COMPLETED,
                        error = null
                    )

                is AzerBrowserDownloadFlowResult88.Failed ->
                    old.copy(
                        status = AzerBrowserDownloadFlowStatus88.FAILED,
                        error = result.message
                    )

                is AzerBrowserDownloadFlowResult88.Cancelled ->
                    old.copy(
                        status = AzerBrowserDownloadFlowStatus88.CANCELLED,
                        error = null
                    )
            }
        }

        registry.unregister(id)

        if (item == null) {
            completedIds.remove(id)
            return false
        }

        when (result) {
            is AzerBrowserDownloadFlowResult88.Completed ->
                eventBus.emit(
                    AzerBrowserDownloadFlowEvent88.Completed(id)
                )

            is AzerBrowserDownloadFlowResult88.Failed ->
                eventBus.emit(
                    AzerBrowserDownloadFlowEvent88.Failed(
                        id,
                        result.message
                    )
                )

            is AzerBrowserDownloadFlowResult88.Cancelled ->
                eventBus.emit(
                    AzerBrowserDownloadFlowEvent88.Cancelled(id)
                )
        }

        return true
    }

    fun wasCompleted(id: String): Boolean {
        return completedIds.contains(id)
    }
}
