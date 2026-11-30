package com.azer.browser

import java.io.File
import java.io.IOException

class AzerBrowserDownloadEngineWorker77(
    private val config: AzerBrowserDownloadEngineConfig77,
    private val connectionFactory: AzerBrowserDownloadEngineConnection77,
    private val fileProvider: AzerBrowserDownloadEngineFileProvider77,
    private val writer: AzerBrowserDownloadEngineFileWriter77,
    private val cleanup: AzerBrowserDownloadEngineCleanup77
) {

    fun run(
        task: AzerBrowserDownloadEngineTask77,
        listener: AzerBrowserDownloadEngineListener77
    ) {

        var connection: java.net.HttpURLConnection? = null
        var outputFile: File? = null

        try {

            if (!AzerBrowserDownloadEngineUrlValidator77.isValid(
                    task.request.url
                )
            ) {
                throw IllegalArgumentException("Invalid URL")
            }

            outputFile = fileProvider.prepare(task.request)

            connection = connectionFactory.open(task.request)

            val responseCode = connection.responseCode

            val error =
                AzerBrowserDownloadEngineValidator77.validateResponse(
                    responseCode
                )

            if (error != null) {
                throw IOException("HTTP $responseCode")
            }

            task.totalBytes =
                connection.contentLengthLong.takeIf { it >= 0 }
                    ?: -1L

            listener.onStarted(task.request.id)

            val speedTracker =
                AzerBrowserDownloadEngineSpeed77()

            connection.inputStream.use { input ->

                writer.write(
                    input = input,
                    file = outputFile,
                    task = task,
                    bufferSize = config.bufferSize
                ) { bytes ->

                    task.currentSpeed =
                        speedTracker.calculate(bytes)

                    val total = task.totalBytes

                    listener.onProgress(
                        AzerBrowserDownloadEngineProgress77(
                            taskId = task.request.id,
                            downloadedBytes = bytes,
                            totalBytes = total,
                            percent =
                                AzerBrowserDownloadEngineSize77.percent(
                                    bytes,
                                    total
                                ),
                            speedBytesPerSecond =
                                task.currentSpeed
                        )
                    )
                }
            }

            task.finished.set(true)

            listener.onCompleted(
                AzerBrowserDownloadEngineResult77(
                    taskId = task.request.id,
                    success = true,
                    filePath = outputFile.absolutePath,
                    downloadedBytes = task.downloadedBytes,
                    error = null,
                    message = "İndirme tamamlandı."
                )
            )

        } catch (e: InterruptedException) {

            Thread.currentThread().interrupt()

            cleanup.deletePartial(outputFile)

            task.finished.set(true)

            listener.onFailed(
                AzerBrowserDownloadEngineResult77(
                    taskId = task.request.id,
                    success = false,
                    filePath = null,
                    downloadedBytes = task.downloadedBytes,
                    error = AzerBrowserDownloadEngineError77.CANCELLED,
                    message = "İndirme durduruldu."
                )
            )

        } catch (e: Exception) {

            task.finished.set(true)

            val errorType = when (e) {
                is java.net.MalformedURLException ->
                    AzerBrowserDownloadEngineError77.INVALID_URL

                is IOException ->
                    AzerBrowserDownloadEngineError77.CONNECTION_FAILED

                else ->
                    AzerBrowserDownloadEngineError77.UNKNOWN
            }

            listener.onFailed(
                AzerBrowserDownloadEngineResult77(
                    taskId = task.request.id,
                    success = false,
                    filePath = outputFile?.absolutePath,
                    downloadedBytes = task.downloadedBytes,
                    error = errorType,
                    message = e.message ?: "İndirme başarısız."
                )
            )

        } finally {
            connection?.disconnect()
        }
    }
}
