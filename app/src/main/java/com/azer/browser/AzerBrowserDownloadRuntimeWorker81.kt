package com.azer.browser

import java.io.File
import java.io.FileOutputStream

class AzerBrowserDownloadRuntimeWorker81(
    private val config: AzerBrowserDownloadRuntimeConfig81
) {

    fun execute(
        task: AzerBrowserDownloadRuntimeTask81,
        listener: AzerBrowserDownloadRuntimeListener81
    ): AzerBrowserDownloadRuntimeResult81 {

        var connection: java.net.HttpURLConnection? = null
        var output: FileOutputStream? = null

        try {
            if (task.cancelled.get()) {
                return cancelled(task, listener)
            }

            val target =
                AzerBrowserDownloadRuntimeFile81.prepare(task.request)

            val temp =
                AzerBrowserDownloadRuntimeFile81.temporary(target)

            connection =
                AzerBrowserDownloadRuntimeConnection81.open(
                    task.request,
                    config
                )

            val total = connection.contentLengthLong
            task.totalBytes = total
            task.state = AzerBrowserDownloadRuntimeState81.RUNNING

            listener.onEvent(
                AzerBrowserDownloadRuntimeEvent81.Started(task.id)
            )

            output = FileOutputStream(temp, false)

            connection.inputStream.use { input ->

                val buffer = ByteArray(config.bufferSize)

                while (true) {
                    if (task.cancelled.get()) {
                        throw InterruptedException("Download cancelled")
                    }

                    val count = input.read(buffer)

                    if (count == -1) break

                    output.write(buffer, 0, count)
                    task.downloadedBytes += count

                    listener.onEvent(
                        AzerBrowserDownloadRuntimeEvent81.Progress(
                            task.id,
                            task.downloadedBytes,
                            total
                        )
                    )
                }
            }

            output.flush()
            output.close()
            output = null

            if (task.cancelled.get()) {
                temp.delete()
                return cancelled(task, listener)
            }

            if (total >= 0 && task.downloadedBytes != total) {
                throw IllegalStateException("İndirilen dosyanın boyutu uyuşmuyor")
            }

            if (target.exists()) {
                throw IllegalStateException("Hedef dosya zaten mevcut")
            }

            if (!temp.renameTo(target)) {
                throw IllegalStateException("Dosya kaydedilemedi")
            }

            task.state = AzerBrowserDownloadRuntimeState81.COMPLETED

            listener.onEvent(
                AzerBrowserDownloadRuntimeEvent81.Completed(
                    task.id,
                    target.absolutePath
                )
            )

            return AzerBrowserDownloadRuntimeResult81(
                id = task.id,
                success = true,
                filePath = target.absolutePath,
                downloadedBytes = task.downloadedBytes
            )

        } catch (e: InterruptedException) {

            task.state = AzerBrowserDownloadRuntimeState81.CANCELLED

            return cancelled(task, listener)

        } catch (e: Exception) {

            task.state = AzerBrowserDownloadRuntimeState81.FAILED
            task.error = e.message ?: "İndirme başarısız"

            listener.onEvent(
                AzerBrowserDownloadRuntimeEvent81.Failed(
                    task.id,
                    task.error!!
                )
            )

            return AzerBrowserDownloadRuntimeResult81(
                id = task.id,
                success = false,
                downloadedBytes = task.downloadedBytes,
                error = task.error
            )

        } finally {
            try {
                output?.close()
            } catch (_: Exception) {
            }

            connection?.disconnect()
        }
    }

    private fun cancelled(
        task: AzerBrowserDownloadRuntimeTask81,
        listener: AzerBrowserDownloadRuntimeListener81
    ): AzerBrowserDownloadRuntimeResult81 {

        task.state = AzerBrowserDownloadRuntimeState81.CANCELLED

        listener.onEvent(
            AzerBrowserDownloadRuntimeEvent81.Cancelled(task.id)
        )

        return AzerBrowserDownloadRuntimeResult81(
            id = task.id,
            success = false,
            downloadedBytes = task.downloadedBytes,
            error = "İndirme iptal edildi"
        )
    }
}
