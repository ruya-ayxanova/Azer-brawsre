package com.azer.browser

class AzerBrowserDownloadQueueRuntimeObserver83(
    private val runner: AzerBrowserDownloadQueueRunner82,
    private val guard: AzerBrowserDownloadQueueCompletionGuard83
) : AzerBrowserUnifiedDownloadListener80 {

    override fun onEvent(event: AzerBrowserUnifiedDownloadEvent80) {

        when (event) {

            is AzerBrowserUnifiedDownloadEvent80.Finished -> {
                if (guard.mark(event.record.id)) {
                    runner.onFinished(
                        event.record.id,
                        success = true
                    )
                }
            }

            is AzerBrowserUnifiedDownloadEvent80.Error -> {
                if (guard.mark(event.id)) {
                    runner.onFinished(
                        event.id,
                        success = false,
                        error = event.message
                    )
                }
            }

            is AzerBrowserUnifiedDownloadEvent80.Updated -> {
                when (event.record.status) {
                    AzerBrowserUnifiedDownloadStatus80.CANCELLED -> {
                        if (guard.mark(event.record.id)) {
                            runner.onFinished(
                                event.record.id,
                                success = false,
                                error = "İndirme iptal edildi"
                            )
                        }
                    }

                    AzerBrowserUnifiedDownloadStatus80.FAILED -> {
                        if (guard.mark(event.record.id)) {
                            runner.onFinished(
                                event.record.id,
                                success = false,
                                error = event.record.error
                            )
                        }
                    }

                    else -> Unit
                }
            }

            else -> Unit
        }
    }
}
