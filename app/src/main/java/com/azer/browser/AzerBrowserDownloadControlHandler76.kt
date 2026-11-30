package com.azer.browser

class AzerBrowserDownloadControlHandler76(
    private val store: AzerBrowserDownloadControlStore76,
    private val engine: AzerBrowserDownloadControlEngine76,
    private val systemCancel: AzerBrowserDownloadSystemCancel76?
) {

    fun execute(
        command: AzerBrowserDownloadControlCommand76
    ): AzerBrowserDownloadControlResult76 {

        val task = store.get(command.taskId)
            ?: return AzerBrowserDownloadControlResult76(
                false,
                command.taskId,
                "İndirme bulunamadı.",
                AzerBrowserDownloadControlStatus76.FAILED
            )

        if (task.systemDownloadId != null &&
            command.type != AzerBrowserDownloadControlType76.CANCEL
        ) {
            return AzerBrowserDownloadControlResult76(
                false,
                task.id,
                "Android sistem indirmesinde duraklat/devam desteklenmiyor.",
                task.status
            )
        }

        val next = AzerBrowserDownloadControlStateMachine76.nextStatus(
            task.status,
            command.type
        )

        if (next == null) {
            return AzerBrowserDownloadControlResult76(
                false,
                task.id,
                "Bu işlem mevcut indirme durumunda yapılamaz.",
                task.status
            )
        }

        val performed = when (command.type) {

            AzerBrowserDownloadControlType76.PAUSE ->
                engine.pause(task.id)

            AzerBrowserDownloadControlType76.RESUME ->
                engine.resume(task.id)

            AzerBrowserDownloadControlType76.CANCEL -> {
                if (task.systemDownloadId != null) {
                    systemCancel?.cancel(task.systemDownloadId) == true
                } else {
                    engine.cancel(task.id)
                }
            }
        }

        if (!performed) {
            return AzerBrowserDownloadControlResult76(
                false,
                task.id,
                "İşlem gerçekleştirilemedi.",
                task.status
            )
        }

        store.update(task.id) {
            it.copy(status = next)
        }

        return AzerBrowserDownloadControlResult76(
            true,
            task.id,
            when (command.type) {
                AzerBrowserDownloadControlType76.PAUSE -> "İndirme duraklatıldı."
                AzerBrowserDownloadControlType76.RESUME -> "İndirme devam ediyor."
                AzerBrowserDownloadControlType76.CANCEL -> "İndirme iptal edildi."
            },
            next
        )
    }
}
