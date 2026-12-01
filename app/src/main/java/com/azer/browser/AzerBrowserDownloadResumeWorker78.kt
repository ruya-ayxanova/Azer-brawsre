package com.azer.browser

import java.io.File
import java.net.HttpURLConnection

class AzerBrowserDownloadResumeWorker78(
    private val config: AzerBrowserDownloadResumeConfig78,
    private val files: AzerBrowserDownloadResumeFile78,
    private val metadataStore:
        AzerBrowserDownloadResumeMetadataStore78
) {

    private val connectionFactory =
        AzerBrowserDownloadResumeConnection78(config)

    private val writer =
        AzerBrowserDownloadResumeWriter78()

    private val finalizer =
        AzerBrowserDownloadResumeFileFinalizer78()

    fun run(
        state: AzerBrowserDownloadResumeState78,
        listener: AzerBrowserDownloadResumeListener78
    ) {

        var connection: HttpURLConnection? = null
        var partial: File? = null

        try {

            files.ensureDirectory()

            partial = files.partial(state.fileName)

            val metadataFile =
                files.metadata(state.fileName)

            val savedMetadata =
                metadataStore.load(metadataFile)

            val sameDownload =
                savedMetadata?.url == state.url &&
                        partial.exists()

            var offset = if (sameDownload) {
                partial.length()
            } else {
                0L
            }

            if (!sameDownload) {
                if (partial.exists()) partial.delete()
                metadataStore.delete(metadataFile)
            }

            state.downloadedBytes = offset

            connection = connectionFactory.open(
                state,
                savedMetadata.takeIf { sameDownload },
                offset
            )

            val code = connection.responseCode

            if (code !in 200..299) {
                throw IllegalStateException("HTTP $code")
            }

            val response =
                AzerBrowserDownloadResumeResponseParser78.parse(
                    connection,
                    offset
                )

            if (code == 206 && !response.append) {
                throw IllegalStateException(
                    "Sunucu geçersiz Range yanıtı verdi."
                )
            }

            // HTTP 200: sunucu Range isteğini dikkate almamış.
            // Eski dosyanın sonuna ekleme yapılmaz.
            val append = response.append

            if (!append) {
                offset = 0L
                state.downloadedBytes = 0L
            }

            state.totalBytes = response.totalBytes
            state.etag = response.etag
            state.lastModified = response.lastModified
            state.status =
                AzerBrowserDownloadResumeStatus78.DOWNLOADING

            listener.onStarted(state.id)

            val total = writer.write(
                input = connection.inputStream,
                file = partial,
                append = append,
                state = state,
                bufferSize = config.bufferSize
            ) { bytes ->

                state.downloadedBytes = bytes

                val percent = if (state.totalBytes > 0) {
                    ((bytes * 100) / state.totalBytes)
                        .toInt()
                        .coerceIn(0, 100)
                } else {
                    0
                }

                metadataStore.save(
                    metadataFile,
                    AzerBrowserDownloadResumeMetadata78(
                        url = state.url,
                        fileName = state.fileName,
                        downloadedBytes = bytes,
                        totalBytes = state.totalBytes,
                        etag = state.etag,
                        lastModified = state.lastModified
                    )
                )

                listener.onProgress(
                    state.id,
                    bytes,
                    state.totalBytes,
                    percent
                )
            }

            if (state.isCancelled()) {
                state.status =
                    AzerBrowserDownloadResumeStatus78.CANCELLED
                partial.delete()
                metadataStore.delete(metadataFile)
                listener.onFailed(state.id, "İndirme iptal edildi.")
                return
            }

            if (state.isPaused()) {
                state.status =
                    AzerBrowserDownloadResumeStatus78.PAUSED

                metadataStore.save(
                    metadataFile,
                    AzerBrowserDownloadResumeMetadata78(
                        url = state.url,
                        fileName = state.fileName,
                        downloadedBytes = total,
                        totalBytes = state.totalBytes,
                        etag = state.etag,
                        lastModified = state.lastModified
                    )
                )

                listener.onPaused(state.id, total)
                return
            }

            if (state.totalBytes > 0 &&
                total != state.totalBytes
            ) {
                throw IllegalStateException(
                    "İndirilen dosya boyutu tamamlanmadı."
                )
            }

            val destination =
                files.completed(state.fileName)

            val finalFile =
                finalizer.finalizeDownload(
                    partial,
                    destination
                )

            metadataStore.delete(metadataFile)

            state.downloadedBytes = finalFile.length()
            state.status =
                AzerBrowserDownloadResumeStatus78.COMPLETED

            listener.onCompleted(
                state.id,
                finalFile.absolutePath
            )

        } catch (e: InterruptedException) {

            state.status =
                AzerBrowserDownloadResumeStatus78.CANCELLED

            partial?.delete()

            listener.onFailed(
                state.id,
                "İndirme iptal edildi."
            )

        } catch (e: Exception) {

            if (state.isCancelled()) {
                state.status =
                    AzerBrowserDownloadResumeStatus78.CANCELLED

                partial?.delete()

                listener.onFailed(
                    state.id,
                    "İndirme iptal edildi."
                )
            } else if (state.isPaused()) {
                state.status =
                    AzerBrowserDownloadResumeStatus78.PAUSED

                listener.onPaused(
                    state.id,
                    state.downloadedBytes
                )
            } else {
                state.status =
                    AzerBrowserDownloadResumeStatus78.FAILED

                listener.onFailed(
                    state.id,
                    e.message ?: "İndirme başarısız."
                )
            }

        } finally {
            connection?.disconnect()
        }
    }
}
