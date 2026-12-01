package com.azer.browser

class AzerBrowserDownloadFlowCancel88(
    private val engine: AzerBrowserDownloadFlowEngine88,
    private val queue: AzerBrowserDownloadFlowQueue88,
    private val registry: AzerBrowserDownloadFlowRegistry88,
    private val completion: AzerBrowserDownloadFlowCompletion88
) {

    fun cancel(id: String): Boolean {

        if (queue.remove(id)) {
            return completion.finish(
                id,
                AzerBrowserDownloadFlowResult88.Cancelled
            )
        }

        if (!registry.contains(id)) {
            return false
        }

        val accepted = try {
            engine.cancel(id)
        } catch (_: Exception) {
            false
        }

        if (!accepted) return false

        return completion.finish(
            id,
            AzerBrowserDownloadFlowResult88.Cancelled
        )
    }
}
