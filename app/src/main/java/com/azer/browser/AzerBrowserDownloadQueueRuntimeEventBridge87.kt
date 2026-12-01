package com.azer.browser

class AzerBrowserDownloadQueueRuntimeEventBridge87(
    private val eventBus: AzerBrowserDownloadQueueBridgeEventBus87
) : AzerBrowserDownloadIntegrationListener84 {

    override fun onEvent(event: AzerBrowserDownloadIntegrationEvent84) {
        when (event) {
            is AzerBrowserDownloadIntegrationEvent84.Added ->
                eventBus.emit(
                    AzerBrowserDownloadQueueBridgeEvent87.Added(
                        event.item.id
                    )
                )

            is AzerBrowserDownloadIntegrationEvent84.Started ->
                eventBus.emit(
                    AzerBrowserDownloadQueueBridgeEvent87.Started(event.id)
                )

            is AzerBrowserDownloadIntegrationEvent84.Progress ->
                eventBus.emit(
                    AzerBrowserDownloadQueueBridgeEvent87.Progress(
                        event.id,
                        event.downloaded,
                        event.total
                    )
                )

            is AzerBrowserDownloadIntegrationEvent84.Completed ->
                eventBus.emit(
                    AzerBrowserDownloadQueueBridgeEvent87.Completed(event.id)
                )

            is AzerBrowserDownloadIntegrationEvent84.Failed ->
                eventBus.emit(
                    AzerBrowserDownloadQueueBridgeEvent87.Failed(
                        event.id,
                        event.message
                    )
                )

            is AzerBrowserDownloadIntegrationEvent84.Cancelled ->
                eventBus.emit(
                    AzerBrowserDownloadQueueBridgeEvent87.Cancelled(event.id)
                )

            is AzerBrowserDownloadIntegrationEvent84.QueueChanged -> Unit
        }
    }
}
